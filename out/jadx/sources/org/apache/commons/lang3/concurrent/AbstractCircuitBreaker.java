package org.apache.commons.lang3.concurrent;

/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractCircuitBreaker<T> implements CircuitBreaker<T> {

    /* JADX INFO: loaded from: classes6.dex */
    protected enum State {
        CLOSED { // from class: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.State.1
        },
        OPEN { // from class: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.State.2
        }
    }
}
