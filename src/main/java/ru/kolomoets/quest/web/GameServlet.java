package ru.kolomoets.quest.web;

import ru.kolomoets.quest.logic.BaronStory;
import ru.kolomoets.quest.logic.StepResult;
import ru.kolomoets.quest.model.GameState;
import ru.kolomoets.quest.model.Node;
import ru.kolomoets.quest.model.Outcome;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.*;
import java.io.IOException;

@WebServlet(urlPatterns = {"/game"})
public class GameServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(true);

        BaronStory story = (BaronStory) session.getAttribute("story");
        if (story == null) {
            story = new BaronStory();
            session.setAttribute("story", story);
        }

        GameState state = (GameState) session.getAttribute("state");
        if (state == null) {
            state = new GameState(story.getStartId(), "Гость");
            session.setAttribute("state", state);
        }

        Node node = story.getNode(state.getCurrentNodeId());
        req.setAttribute("node", node);
        req.setAttribute("state", state);

        req.getRequestDispatcher("/game.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        HttpSession session = req.getSession(true);
        BaronStory story = (BaronStory) session.getAttribute("story");
        GameState state = (GameState) session.getAttribute("state");

        if ("true".equals(req.getParameter("restart"))) {
            story.restart(state);
            resp.sendRedirect(req.getContextPath() + "/game");
            return;
        }

        String current = state.getCurrentNodeId();
        String option = req.getParameter("optionIndex");
        int idx = 0;
        try {
            idx = Integer.parseInt(option);
        } catch (Exception ignored) {}

        StepResult result = story.apply(current, idx);
        state.setCurrentNodeId(result.getNextId());

        Outcome o = result.getOutcome();
        if (o == Outcome.WIN) state.incWin();
        else if (o == Outcome.LOSE) state.incLose();
        else if (o == Outcome.NEUTRAL) state.incNeutral();

        resp.sendRedirect(req.getContextPath() + "/game");
    }
}
