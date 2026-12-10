package com.arkivanov.essenty.backhandler;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\n\b&\u0018\u0000 #2\u00020\u0001:\u0001'B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\r\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u000f\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000bH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0011R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\b0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001fR+\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Lcom/arkivanov/essenty/backhandler/BackCallback;", "", "", "isEnabled", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "<init>", "(ZI)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;)V", "i", "e", "()V", "Lcom/arkivanov/essenty/backhandler/BackEvent;", "backEvent", "h", "(Lcom/arkivanov/essenty/backhandler/BackEvent;)V", "g", "f", "a", "I", "c", "()I", "setPriority", "(I)V", "", "Ljava/util/Set;", "enabledListeners", "<set-?>", "Lkotlin/properties/ReadWriteProperty;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "j", "(Z)V", "Companion", "back-handler_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class BackCallback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int priority;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Set enabledListeners;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ReadWriteProperty isEnabled;

    /* JADX INFO: renamed from: e */
    static final /* synthetic */ KProperty[] f61741e = {Reflection.m151771f(new MutablePropertyReference1Impl(BackCallback.class, "isEnabled", "isEnabled()Z", 0))};

    public BackCallback(boolean z2, int i3) {
        this.priority = i3;
        this.enabledListeners = SetsKt.m151242e();
        Delegates delegates = Delegates.f175996a;
        final Boolean boolValueOf = Boolean.valueOf(z2);
        this.isEnabled = new ObservableProperty<Boolean>(boolValueOf) { // from class: com.arkivanov.essenty.backhandler.BackCallback$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty property, Object oldValue, Object newValue) {
                Intrinsics.m151744j(property, "property");
                Boolean bool = (Boolean) newValue;
                bool.booleanValue();
                ((Boolean) oldValue).booleanValue();
                Iterator it = this.enabledListeners.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(bool);
                }
            }
        };
    }

    public /* synthetic */ BackCallback(boolean z2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? true : z2, (i4 & 2) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: b */
    public final void m55087b(Function1 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.enabledListeners = SetsKt.m151250m(this.enabledListeners, listener);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m55089d() {
        return ((Boolean) this.isEnabled.getValue(this, f61741e[0])).booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo54850e();

    /* JADX INFO: renamed from: f */
    public void mo54851f() {
    }

    /* JADX INFO: renamed from: g */
    public void mo54852g(BackEvent backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
    }

    /* JADX INFO: renamed from: h */
    public void mo54853h(BackEvent backEvent) {
        Intrinsics.m151744j(backEvent, "backEvent");
    }

    /* JADX INFO: renamed from: i */
    public final void m55090i(Function1 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.enabledListeners = SetsKt.m151248k(this.enabledListeners, listener);
    }

    /* JADX INFO: renamed from: j */
    public final void m55091j(boolean z2) {
        this.isEnabled.setValue(this, f61741e[0], Boolean.valueOf(z2));
    }
}
