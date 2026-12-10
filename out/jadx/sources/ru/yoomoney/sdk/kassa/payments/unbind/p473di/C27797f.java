package ru.yoomoney.sdk.kassa.payments.unbind.p473di;

import androidx.p504lifecycle.ViewModel;
import com.json.mediationsdk.logger.IronSourceError;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.unbind.InterfaceC27816w;
import ru.yoomoney.sdk.march.CodeKt;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.di.f */
/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27797f implements Factory<ViewModel> {

    /* JADX INFO: renamed from: a */
    public final C27794c f193948a;

    /* JADX INFO: renamed from: b */
    public final Provider f193949b;

    /* JADX INFO: renamed from: c */
    public final Provider f193950c;

    public C27797f(C27794c c27794c, Provider provider, Provider provider2) {
        this.f193948a = c27794c;
        this.f193949b = provider;
        this.f193950c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27794c c27794c = this.f193948a;
        InterfaceC27313f0 reporter = (InterfaceC27313f0) this.f193949b.get();
        InterfaceC27816w unbindCardUseCase = (InterfaceC27816w) this.f193950c.get();
        c27794c.getClass();
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(unbindCardUseCase, "unbindCardUseCase");
        return (ViewModel) Preconditions.m143820e(CodeKt.m167209e("UNBIND_CARD", C27792a.f193939g, new C27793b(reporter, unbindCardUseCase), null, null, null, null, null, null, null, null, IronSourceError.ERROR_INIT_ALREADY_FINISHED, null));
    }
}
