package com.google.firebase.heartbeatinfo;

/* JADX INFO: loaded from: classes.dex */
public interface HeartBeatInfo {

    public enum HeartBeat {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);


        /* JADX INFO: renamed from: b */
        private final int f90985b;

        HeartBeat(int i3) {
            this.f90985b = i3;
        }

        /* JADX INFO: renamed from: b */
        public int m85048b() {
            return this.f90985b;
        }
    }

    /* JADX INFO: renamed from: a */
    HeartBeat mo85043a(String str);
}
