package com.kursx.smartbook.settings.booksettings;

import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class BookSettingsViewModel$refresh$4 extends FunctionReferenceImpl implements Function0<Unit> {
    BookSettingsViewModel$refresh$4(Object obj) {
        super(0, obj, BookSettingsViewModel.class, ToolBar.REFRESH, "refresh()V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m107179M() {
        ((BookSettingsViewModel) this.receiver).mo107007t();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m107179M();
        return Unit.f175455a;
    }
}
