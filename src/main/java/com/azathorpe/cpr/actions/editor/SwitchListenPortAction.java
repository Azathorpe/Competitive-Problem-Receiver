package com.azathorpe.cpr.actions.editor;

import com.azathorpe.cpr.service.SocketService;
import com.azathorpe.cpr.utils.Bundle;
import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import org.jetbrains.annotations.NotNull;
import com.intellij.openapi.ui.Messages;

/**
 * 切换开启监听端口的功能
 * @author Azathorpe
 * @version 1.0
 */
public class SwitchListenPortAction extends AnAction {
    @Override
    public void actionPerformed(@NotNull AnActionEvent anActionEvent) {
        if(SocketService.isRunning()) {
            SocketService.stopServer();
            Messages.showInfoMessage(Bundle.message("switchListenPort.stopService"), Bundle.message("switchListenPort.stopService.title"));
            System.out.println("Stopped the Service");
        }
        else {
            SocketService.startServer();
            Messages.showInfoMessage(Bundle.message("switchListenPort.startService"), Bundle.message( "switchListenPort.startService.title"));
            System.out.println("Start the Service");
        }
    }
}
