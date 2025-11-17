package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class HelloModelTest {

    @Test
    @DisplayName("Calling sendMessage should call connection send")
    void sendMessageCallsConnectionWithMessageToSend() {

        var spy = new NtfyConnectionSpy();
        var model = new HelloModel(spy);

        model.setMessageToSend("Hello");

        model.sendMessage();

        assertThat(spy.message).isEqualTo("Hello");
    }

}