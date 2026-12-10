package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes12.dex */
public class ThreadUtils {

    /* JADX INFO: renamed from: a */
    public static final AlwaysTruePredicate f185510a = new AlwaysTruePredicate();

    /* JADX INFO: loaded from: classes8.dex */
    private static final class AlwaysTruePredicate implements ThreadPredicate, ThreadGroupPredicate {
        private AlwaysTruePredicate() {
        }
    }

    public static class NamePredicate implements ThreadPredicate, ThreadGroupPredicate {
    }

    /* JADX INFO: loaded from: classes8.dex */
    @FunctionalInterface
    public interface ThreadGroupPredicate {
    }

    public static class ThreadIdPredicate implements ThreadPredicate {
    }

    /* JADX INFO: loaded from: classes8.dex */
    @FunctionalInterface
    public interface ThreadPredicate {
    }
}
