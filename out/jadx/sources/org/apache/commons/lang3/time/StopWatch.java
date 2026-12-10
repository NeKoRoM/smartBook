package org.apache.commons.lang3.time;

import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
public class StopWatch {

    /* JADX INFO: renamed from: a */
    private final String f185905a;

    /* JADX INFO: renamed from: b */
    private State f185906b;

    /* JADX INFO: renamed from: c */
    private long f185907c;

    /* JADX INFO: renamed from: d */
    private long f185908d;

    /* JADX INFO: loaded from: classes13.dex */
    private enum SplitState {
        SPLIT,
        UNSPLIT
    }

    /* JADX INFO: loaded from: classes2.dex */
    private enum State {
        RUNNING { // from class: org.apache.commons.lang3.time.StopWatch.State.1
        },
        STOPPED { // from class: org.apache.commons.lang3.time.StopWatch.State.2
        },
        SUSPENDED { // from class: org.apache.commons.lang3.time.StopWatch.State.3
        },
        UNSTARTED { // from class: org.apache.commons.lang3.time.StopWatch.State.4
        }
    }

    /* JADX INFO: renamed from: a */
    public String m163585a() {
        return DurationFormatUtils.m163512d(m163587c());
    }

    /* JADX INFO: renamed from: b */
    public long m163586b() {
        long jNanoTime;
        long j3;
        State state = this.f185906b;
        if (state == State.STOPPED || state == State.SUSPENDED) {
            jNanoTime = this.f185908d;
            j3 = this.f185907c;
        } else {
            if (state == State.UNSTARTED) {
                return 0L;
            }
            if (state != State.RUNNING) {
                throw new IllegalStateException("Illegal running state has occurred.");
            }
            jNanoTime = System.nanoTime();
            j3 = this.f185907c;
        }
        return jNanoTime - j3;
    }

    /* JADX INFO: renamed from: c */
    public long m163587c() {
        return m163586b() / 1000000;
    }

    public String toString() {
        String string = Objects.toString(this.f185905a, "");
        String strM163585a = m163585a();
        if (string.isEmpty()) {
            return strM163585a;
        }
        return string + " " + strM163585a;
    }
}
