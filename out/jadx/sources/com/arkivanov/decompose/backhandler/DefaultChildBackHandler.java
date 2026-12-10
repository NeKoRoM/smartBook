package com.arkivanov.decompose.backhandler;

import com.arkivanov.essenty.backhandler.BackCallback;
import com.arkivanov.essenty.backhandler.BackCallbackKt;
import com.arkivanov.essenty.backhandler.BackDispatcher;
import com.arkivanov.essenty.backhandler.BackDispatcherKt;
import com.arkivanov.essenty.backhandler.BackHandler;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.Unit;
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

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00048V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b\u0005\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, m150671d2 = {"Lcom/arkivanov/decompose/backhandler/DefaultChildBackHandler;", "Lcom/arkivanov/decompose/backhandler/ChildBackHandler;", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "parent", "", "isEnabled", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "Lcom/arkivanov/essenty/backhandler/BackDispatcher;", "delegate", "<init>", "(Lcom/arkivanov/essenty/backhandler/BackHandler;ZILcom/arkivanov/essenty/backhandler/BackDispatcher;)V", "", "j", "()V", "Lcom/arkivanov/essenty/backhandler/BackCallback;", "callback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/arkivanov/essenty/backhandler/BackCallback;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/backhandler/BackCallback;)V", "e", "start", "stop", "a", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "Lcom/arkivanov/essenty/backhandler/BackDispatcher;", "c", "Lcom/arkivanov/essenty/backhandler/BackCallback;", "parentCallback", "<set-?>", "Lkotlin/properties/ReadWriteProperty;", "()Z", "setEnabled", "(Z)V", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DefaultChildBackHandler implements ChildBackHandler, BackHandler {

    /* JADX INFO: renamed from: e */
    static final /* synthetic */ KProperty[] f61161e = {Reflection.m151771f(new MutablePropertyReference1Impl(DefaultChildBackHandler.class, "isEnabled", "isEnabled()Z", 0))};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BackHandler parent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BackDispatcher delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final BackCallback parentCallback;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ReadWriteProperty isEnabled;

    public DefaultChildBackHandler(BackHandler parent, boolean z2, int i3, BackDispatcher delegate) {
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(delegate, "delegate");
        this.parent = parent;
        this.delegate = delegate;
        this.parentCallback = BackCallbackKt.m55092a(false, i3, new DefaultChildBackHandler$parentCallback$1(delegate), new DefaultChildBackHandler$parentCallback$2(delegate), new DefaultChildBackHandler$parentCallback$3(delegate), new DefaultChildBackHandler$parentCallback$4(delegate));
        Delegates delegates = Delegates.f175996a;
        final Boolean boolValueOf = Boolean.valueOf(z2);
        this.isEnabled = new ObservableProperty<Boolean>(boolValueOf) { // from class: com.arkivanov.decompose.backhandler.DefaultChildBackHandler$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty property, Object oldValue, Object newValue) {
                Intrinsics.m151744j(property, "property");
                ((Boolean) newValue).booleanValue();
                ((Boolean) oldValue).booleanValue();
                this.m54648j();
            }
        };
        delegate.mo55094a(new Function1<Boolean, Unit>() { // from class: com.arkivanov.decompose.backhandler.DefaultChildBackHandler.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m54652b(boolean z3) {
                DefaultChildBackHandler.this.m54648j();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m54652b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        });
    }

    public /* synthetic */ DefaultChildBackHandler(BackHandler backHandler, boolean z2, int i3, BackDispatcher backDispatcher, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(backHandler, z2, i3, (i4 & 8) != 0 ? BackDispatcherKt.m55099a() : backDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m54648j() {
        this.parentCallback.m55091j(isEnabled() && this.delegate.isEnabled());
    }

    @Override // com.arkivanov.essenty.backhandler.BackHandler
    /* JADX INFO: renamed from: b */
    public void mo54649b(BackCallback callback) {
        Intrinsics.m151744j(callback, "callback");
        this.delegate.mo54649b(callback);
    }

    @Override // com.arkivanov.essenty.backhandler.BackHandler
    /* JADX INFO: renamed from: d */
    public boolean mo54650d(BackCallback callback) {
        Intrinsics.m151744j(callback, "callback");
        return this.delegate.mo54650d(callback);
    }

    @Override // com.arkivanov.essenty.backhandler.BackHandler
    /* JADX INFO: renamed from: e */
    public void mo54651e(BackCallback callback) {
        Intrinsics.m151744j(callback, "callback");
        this.delegate.mo54651e(callback);
    }

    public boolean isEnabled() {
        return ((Boolean) this.isEnabled.getValue(this, f61161e[0])).booleanValue();
    }

    @Override // com.arkivanov.decompose.backhandler.ChildBackHandler
    public void setEnabled(boolean z2) {
        this.isEnabled.setValue(this, f61161e[0], Boolean.valueOf(z2));
    }

    @Override // com.arkivanov.decompose.backhandler.ChildBackHandler
    public void start() {
        if (this.parent.mo54650d(this.parentCallback)) {
            return;
        }
        this.parent.mo54649b(this.parentCallback);
    }

    @Override // com.arkivanov.decompose.backhandler.ChildBackHandler
    public void stop() {
        if (this.parent.mo54650d(this.parentCallback)) {
            this.parent.mo54651e(this.parentCallback);
        }
    }
}
