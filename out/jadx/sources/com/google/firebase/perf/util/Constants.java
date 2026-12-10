package com.google.firebase.perf.util;

/* JADX INFO: loaded from: classes10.dex */
public class Constants {

    /* JADX INFO: loaded from: classes6.dex */
    public enum CounterNames {
        TRACE_EVENT_RATE_LIMITED("_fstec"),
        NETWORK_TRACE_EVENT_RATE_LIMITED("_fsntc"),
        TRACE_STARTED_NOT_STOPPED("_tsns"),
        FRAMES_TOTAL("_fr_tot"),
        FRAMES_SLOW("_fr_slo"),
        FRAMES_FROZEN("_fr_fzn");


        /* JADX INFO: renamed from: b */
        private String f91687b;

        CounterNames(String str) {
            this.f91687b = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f91687b;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public enum TraceNames {
        APP_START_TRACE_NAME("_as"),
        ON_CREATE_TRACE_NAME("_astui"),
        ON_START_TRACE_NAME("_astfd"),
        ON_RESUME_TRACE_NAME("_asti"),
        FOREGROUND_TRACE_NAME("_fs"),
        BACKGROUND_TRACE_NAME("_bs");


        /* JADX INFO: renamed from: b */
        private String f91695b;

        TraceNames(String str) {
            this.f91695b = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f91695b;
        }
    }
}
