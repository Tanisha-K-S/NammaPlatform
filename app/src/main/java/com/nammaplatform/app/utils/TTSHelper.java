package com.nammaplatform.app.utils;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.widget.Toast;
import java.util.Locale;

public class TTSHelper {

    private TextToSpeech tts;
    private boolean isReady = false;
    private Context context;

    public interface TTSCallback {
        void onReady();
        void onError(String message);
    }

    public TTSHelper(Context context, TTSCallback callback) {
        this.context = context;
        tts = new TextToSpeech(context, status -> {
            if (status == TextToSpeech.SUCCESS) {
                // Try Kannada first
                int result = tts.setLanguage(new Locale("kn", "IN"));
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    // Fall back to Hindi (closer phonetics for Indian languages)
                    result = tts.setLanguage(new Locale("hi", "IN"));
                    if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                        // Final fallback: English
                        tts.setLanguage(Locale.ENGLISH);
                    }
                }
                tts.setSpeechRate(0.85f);
                tts.setPitch(1.0f);
                isReady = true;
                if (callback != null) callback.onReady();
            } else {
                if (callback != null) callback.onError("TTS ಆರಂಭಿಸಲು ವಿಫಲವಾಗಿದೆ");
            }
        });
    }

    public void speak(String text) {
        if (!isReady) {
            Toast.makeText(context, "ಭಾಷಣ ಎಂಜಿನ್ ತಯಾರಾಗುತ್ತಿದೆ…", Toast.LENGTH_SHORT).show();
            return;
        }
        tts.stop();
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "NP_UTTERANCE");
    }

    public void stop() {
        if (tts != null) tts.stop();
    }

    public void shutdown() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
    }

    public boolean isReady() {
        return isReady;
    }
}
