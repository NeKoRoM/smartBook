package org.apache.commons.lang3.concurrent;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public class EventCountCircuitBreaker extends AbstractCircuitBreaker<Integer> {

    /* JADX INFO: renamed from: a */
    private static final Map f185628a = m163313a();

    /* JADX INFO: loaded from: classes3.dex */
    private static class CheckIntervalData {
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static abstract class StateStrategy {
        private StateStrategy() {
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class StateStrategyClosed extends StateStrategy {
        private StateStrategyClosed() {
            super();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class StateStrategyOpen extends StateStrategy {
        private StateStrategyOpen() {
            super();
        }
    }

    /* JADX INFO: renamed from: a */
    private static Map m163313a() {
        EnumMap enumMap = new EnumMap(AbstractCircuitBreaker.State.class);
        enumMap.put(AbstractCircuitBreaker.State.CLOSED, new StateStrategyClosed());
        enumMap.put(AbstractCircuitBreaker.State.OPEN, new StateStrategyOpen());
        return enumMap;
    }
}
