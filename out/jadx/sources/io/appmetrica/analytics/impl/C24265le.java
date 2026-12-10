package io.appmetrica.analytics.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.le */
/* JADX INFO: loaded from: classes13.dex */
public final class C24265le implements InterfaceC23367Bc {

    /* JADX INFO: renamed from: a */
    public final Context f165274a;

    /* JADX INFO: renamed from: b */
    public final String f165275b;

    /* JADX INFO: renamed from: c */
    public final String f165276c;

    public C24265le(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        this.f165274a = context;
        this.f165275b = str;
        this.f165276c = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C24265le m145445a(C24265le c24265le, Context context, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            context = c24265le.f165274a;
        }
        if ((i3 & 2) != 0) {
            str = c24265le.f165275b;
        }
        if ((i3 & 4) != 0) {
            str2 = c24265le.f165276c;
        }
        c24265le.getClass();
        return new C24265le(context, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24265le m145446a(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        return new C24265le(context, str, str2);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23367Bc
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo143982a() {
        String string = this.f165274a.getSharedPreferences(this.f165275b, 0).getString(this.f165276c, "");
        return string == null ? "" : string;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24265le)) {
            return false;
        }
        C24265le c24265le = (C24265le) obj;
        return Intrinsics.m151739e(this.f165274a, c24265le.f165274a) && Intrinsics.m151739e(this.f165275b, c24265le.f165275b) && Intrinsics.m151739e(this.f165276c, c24265le.f165276c);
    }

    public final int hashCode() {
        return this.f165276c.hashCode() + ((this.f165275b.hashCode() + (this.f165274a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "PreferencesBasedModuleEntryPoint(context=" + this.f165274a + ", prefName=" + this.f165275b + ", prefValueName=" + this.f165276c + ')';
    }
}
