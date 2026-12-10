package com.arkivanov.decompose.router.children;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0002:\u0003\u0003\u0004\u0005\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/NavEvent;", "E", "", "Back", "Event", "Init", "Lcom/arkivanov/decompose/router/children/NavEvent$Back;", "Lcom/arkivanov/decompose/router/children/NavEvent$Event;", "Lcom/arkivanov/decompose/router/children/NavEvent$Init;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
interface NavEvent<E> {

    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/NavEvent$Back;", "Lcom/arkivanov/decompose/router/children/NavEvent;", "", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final /* data */ class Back implements NavEvent {

        /* JADX INFO: renamed from: a */
        public static final Back f61569a = new Back();

        private Back() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Back);
        }

        public int hashCode() {
            return -1922549033;
        }

        public String toString() {
            return "Back";
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\n\b\u0001\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/NavEvent$Event;", "", "E", "Lcom/arkivanov/decompose/router/children/NavEvent;", NotificationCompat.CATEGORY_EVENT, "<init>", "(Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Event<E> implements NavEvent<E> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Object event;

        public Event(Object event) {
            Intrinsics.m151744j(event, "event");
            this.event = event;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Object getEvent() {
            return this.event;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B%\u0012\u001c\u0010\u0005\u001a\u0018\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007R-\u0010\u0005\u001a\u0018\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/NavEvent$Init;", "", "E", "Lcom/arkivanov/decompose/router/children/NavEvent;", "Lcom/arkivanov/decompose/router/children/Holder;", "holder", "<init>", "(Lcom/arkivanov/decompose/router/children/Holder;)V", "a", "Lcom/arkivanov/decompose/router/children/Holder;", "()Lcom/arkivanov/decompose/router/children/Holder;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Init<E> implements NavEvent<E> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Holder holder;

        public Init(Holder holder) {
            Intrinsics.m151744j(holder, "holder");
            this.holder = holder;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Holder getHolder() {
            return this.holder;
        }
    }
}
