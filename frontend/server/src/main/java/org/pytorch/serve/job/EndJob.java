package org.pytorch.serve.job;

import java.util.Map;
import org.pytorch.serve.util.messages.WorkerCommands;

public class EndJob extends Job {

    public EndJob() {
        super("EndJob", "", WorkerCommands.LOAD, null);
    }

    public void response(
        byte[] body,
        CharSequence contentType,
        int statusCode,
        String statusPhrase,
        Map<String, String> responseHeaders) {
            // no-op
    }

    public void sendError(int status, String error) {
        // no-op
    }

    public boolean isOpen() {
        return false;
    }
}