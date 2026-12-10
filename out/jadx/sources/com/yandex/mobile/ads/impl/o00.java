package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Typeface;
import com.yandex.div.core.font.AbstractC18886a;
import com.yandex.div.core.font.DivTypefaceProvider;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class o00 implements DivTypefaceProvider {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f156116a;

    public o00(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f156116a = context;
    }

    @Override // com.yandex.div.core.font.DivTypefaceProvider
    @Nullable
    public final Typeface getBold() {
        Typeface typefaceM136110a;
        f80 f80VarM136617a = g80.m136617a(this.f156116a);
        return (f80VarM136617a == null || (typefaceM136110a = f80VarM136617a.m136110a()) == null) ? Typeface.DEFAULT_BOLD : typefaceM136110a;
    }

    @Override // com.yandex.div.core.font.DivTypefaceProvider
    @Nullable
    public final Typeface getLight() {
        f80 f80VarM136617a = g80.m136617a(this.f156116a);
        if (f80VarM136617a != null) {
            return f80VarM136617a.m136111b();
        }
        return null;
    }

    @Override // com.yandex.div.core.font.DivTypefaceProvider
    @Nullable
    public final Typeface getMedium() {
        f80 f80VarM136617a = g80.m136617a(this.f156116a);
        if (f80VarM136617a != null) {
            return f80VarM136617a.m136112c();
        }
        return null;
    }

    @Override // com.yandex.div.core.font.DivTypefaceProvider
    @Nullable
    public final Typeface getRegular() {
        f80 f80VarM136617a = g80.m136617a(this.f156116a);
        if (f80VarM136617a != null) {
            return f80VarM136617a.m136113d();
        }
        return null;
    }

    @androidx.annotation.Nullable
    @Deprecated
    public /* bridge */ /* synthetic */ Typeface getRegularLegacy() {
        return AbstractC18886a.m120512a(this);
    }

    @Override // com.yandex.div.core.font.DivTypefaceProvider
    @androidx.annotation.Nullable
    public /* bridge */ /* synthetic */ Typeface getTypefaceFor(int i3) {
        return AbstractC18886a.m120513b(this, i3);
    }
}
