package com.arkivanov.mvikotlin.core.p039rx.internal;

import androidx.core.app.NotificationCompat;
import com.arkivanov.mvikotlin.core.p039rx.Disposable;
import com.arkivanov.mvikotlin.core.p039rx.DisposableKt;
import com.arkivanov.mvikotlin.core.p039rx.Observer;
import com.arkivanov.mvikotlin.core.p039rx.Serializer;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u001d\u0010\u001a\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001c\u0010\u0012R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR*\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/mvikotlin/core/rx/internal/Subject;", "<init>", "()V", "Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event;", NotificationCompat.CATEGORY_EVENT, "", "h", "(Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event;)V", "Lcom/arkivanov/mvikotlin/core/rx/Observer;", "observer", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "disposable", "j", "(Lcom/arkivanov/mvikotlin/core/rx/Observer;Lcom/arkivanov/mvikotlin/core/rx/Disposable;)V", "value", "i", "(Ljava/lang/Object;)V", "f", "g", "(Lcom/arkivanov/mvikotlin/core/rx/Disposable;)V", "a", "(Lcom/arkivanov/mvikotlin/core/rx/Observer;)Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "onNext", "onComplete", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/arkivanov/mvikotlin/core/rx/Observer;)V", "e", "Lcom/arkivanov/mvikotlin/core/rx/Serializer;", "Lcom/arkivanov/mvikotlin/core/rx/Serializer;", "serializer", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "observers", "", "isActive", "()Z", "Event", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public class BaseSubject<T> implements Subject<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Serializer serializer = new Serializer(new BaseSubject$serializer$1(this));

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Map observers = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002:\u0004\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "()V", "OnComplete", "OnDispose", "OnNext", "OnSubscribe", "Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event$OnComplete;", "Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event$OnDispose;", "Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event$OnNext;", "Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event$OnSubscribe;", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    static abstract class Event<T> {

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event$OnComplete;", "Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event;", "", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final /* data */ class OnComplete extends Event {

            /* JADX INFO: renamed from: a */
            public static final OnComplete f61861a = new OnComplete();

            private OnComplete() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof OnComplete);
            }

            public int hashCode() {
                return -1525461462;
            }

            public String toString() {
                return "OnComplete";
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event$OnDispose;", "Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event;", "", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "disposable", "<init>", "(Lcom/arkivanov/mvikotlin/core/rx/Disposable;)V", "a", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "()Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class OnDispose extends Event {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Disposable disposable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnDispose(Disposable disposable) {
                super(null);
                Intrinsics.m151744j(disposable, "disposable");
                this.disposable = disposable;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Disposable getDisposable() {
                return this.disposable;
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0006\b\u0002\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event$OnNext;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event;", "value", "<init>", "(Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class OnNext<T> extends Event<T> {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Object value;

            public OnNext(Object obj) {
                super(null);
                this.value = obj;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Object getValue() {
                return this.value;
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event$OnSubscribe;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event;", "Lcom/arkivanov/mvikotlin/core/rx/Observer;", "observer", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "disposable", "<init>", "(Lcom/arkivanov/mvikotlin/core/rx/Observer;Lcom/arkivanov/mvikotlin/core/rx/Disposable;)V", "a", "Lcom/arkivanov/mvikotlin/core/rx/Observer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/arkivanov/mvikotlin/core/rx/Observer;", "Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "()Lcom/arkivanov/mvikotlin/core/rx/Disposable;", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class OnSubscribe<T> extends Event<T> {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Observer observer;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final Disposable disposable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnSubscribe(Observer observer, Disposable disposable) {
                super(null);
                Intrinsics.m151744j(observer, "observer");
                Intrinsics.m151744j(disposable, "disposable");
                this.observer = observer;
                this.disposable = disposable;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Disposable getDisposable() {
                return this.disposable;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Observer getObserver() {
                return this.observer;
            }
        }

        private Event() {
        }

        public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m55221f() {
        Map map = this.observers;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Disposable disposable = (Disposable) entry.getKey();
                ((Observer) entry.getValue()).onComplete();
                disposable.dispose();
            }
        }
        this.observers = null;
    }

    /* JADX INFO: renamed from: g */
    private final void m55222g(Disposable disposable) {
        Map map = this.observers;
        if (map != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m55223h(Event event) {
        if (event instanceof Event.OnSubscribe) {
            Event.OnSubscribe onSubscribe = (Event.OnSubscribe) event;
            m55225j(onSubscribe.getObserver(), onSubscribe.getDisposable());
        } else if (event instanceof Event.OnNext) {
            m55224i(((Event.OnNext) event).getValue());
        } else if (event instanceof Event.OnComplete) {
            m55221f();
        } else {
            if (!(event instanceof Event.OnDispose)) {
                throw new NoWhenBranchMatchedException();
            }
            m55222g(((Event.OnDispose) event).getDisposable());
        }
        Unit unit = Unit.f175455a;
    }

    /* JADX INFO: renamed from: i */
    private final void m55224i(Object value) {
        Collection collectionValues;
        mo55228e(value);
        Map map = this.observers;
        if (map == null || (collectionValues = map.values()) == null) {
            return;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((Observer) it.next()).onNext(value);
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m55225j(Observer observer, Disposable disposable) {
        Map map = this.observers;
        if (map == null) {
            observer.onComplete();
            disposable.dispose();
        } else {
            map.put(disposable, observer);
            mo55227d(observer);
        }
    }

    @Override // com.arkivanov.mvikotlin.core.p039rx.internal.Subject
    /* JADX INFO: renamed from: a */
    public Disposable mo55226a(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
        Disposable disposableM55212a = DisposableKt.m55212a(new Function1<Disposable, Unit>() { // from class: com.arkivanov.mvikotlin.core.rx.internal.BaseSubject$subscribe$disposable$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m55234b(Disposable Disposable) {
                Intrinsics.m151744j(Disposable, "$this$Disposable");
                this.f61866g.serializer.m55218b(new BaseSubject.Event.OnDispose(Disposable));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m55234b((Disposable) obj);
                return Unit.f175455a;
            }
        });
        this.serializer.m55218b(new Event.OnSubscribe(observer, disposableM55212a));
        return disposableM55212a;
    }

    /* JADX INFO: renamed from: d */
    protected void mo55227d(Observer observer) {
        Intrinsics.m151744j(observer, "observer");
    }

    /* JADX INFO: renamed from: e */
    protected void mo55228e(Object value) {
    }

    @Override // com.arkivanov.mvikotlin.core.p039rx.internal.Subject
    public boolean isActive() {
        return this.observers != null;
    }

    @Override // com.arkivanov.mvikotlin.core.p039rx.internal.Subject, com.arkivanov.mvikotlin.core.p039rx.Observer
    public void onComplete() {
        this.serializer.m55218b(Event.OnComplete.f61861a);
    }

    @Override // com.arkivanov.mvikotlin.core.p039rx.internal.Subject, com.arkivanov.mvikotlin.core.p039rx.Observer
    public void onNext(Object value) {
        this.serializer.m55218b(new Event.OnNext(value));
    }
}
