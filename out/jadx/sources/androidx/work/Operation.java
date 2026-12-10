package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes3.dex */
public interface Operation {

    /* JADX INFO: renamed from: a */
    public static final State.SUCCESS f48739a;

    /* JADX INFO: renamed from: b */
    public static final State.IN_PROGRESS f48740b;

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class State {

        /* JADX INFO: loaded from: classes5.dex */
        public static final class FAILURE extends State {

            /* JADX INFO: renamed from: a */
            private final Throwable f48741a;

            public FAILURE(Throwable th) {
                this.f48741a = th;
            }

            /* JADX INFO: renamed from: a */
            public Throwable m41925a() {
                return this.f48741a;
            }

            public String toString() {
                return "FAILURE (" + this.f48741a.getMessage() + ")";
            }
        }

        public static final class IN_PROGRESS extends State {
            private IN_PROGRESS() {
            }

            public String toString() {
                return "IN_PROGRESS";
            }
        }

        public static final class SUCCESS extends State {
            private SUCCESS() {
            }

            public String toString() {
                return "SUCCESS";
            }
        }

        State() {
        }
    }

    static {
        f48739a = new State.SUCCESS();
        f48740b = new State.IN_PROGRESS();
    }

    /* JADX INFO: renamed from: a */
    ListenableFuture mo41924a();
}
