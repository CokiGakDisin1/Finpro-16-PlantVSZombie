package com.reinathan.frontend.command;


import com.reinathan.frontend.entity.Sun;
import com.reinathan.frontend.manager.GameManager;

import java.util.Collections;

public class CollectSunCommand implements Command {

        private Sun sun;
        public CollectSunCommand(Sun s){
            this.sun = s;
        }

    @Override
    public void execute() {
        if(!sun.collected){
            sun.collected = true;
            GameManager.getInstance().sunPoints += 25;
        }
    }
}
