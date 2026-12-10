package org.koin.androidx.scope;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.koin.android.ext.android.ComponentCallbackExtKt;
import org.koin.android.scope.AndroidScopeComponent;
import org.koin.core.component.KoinScopeComponentKt;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/fragment/app/Fragment;", "", "useParentActivityScope", "Lorg/koin/core/scope/Scope;", "a", "(Landroidx/fragment/app/Fragment;Z)Lorg/koin/core/scope/Scope;", "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/fragment/app/Fragment;Z)Lkotlin/Lazy;", "koin-android_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class FragmentExtKt {
    /* JADX INFO: renamed from: a */
    public static final Scope m164881a(Fragment fragment, boolean z2) {
        Intrinsics.m151744j(fragment, "<this>");
        if (!(fragment instanceof AndroidScopeComponent)) {
            throw new IllegalStateException("Fragment should implement AndroidScopeComponent");
        }
        Scope scopeM164984i = ComponentCallbackExtKt.m164803a(fragment).m164984i(KoinScopeComponentKt.m165000c(fragment));
        if (scopeM164984i == null) {
            scopeM164984i = ComponentActivityExtKt.m164875e(fragment, fragment);
        }
        if (z2) {
            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
            Scope scopeM164876f = ComponentActivityExtKt.m164876f(fragmentActivityRequireActivity);
            if (scopeM164876f != null) {
                scopeM164984i.m165196n(scopeM164876f);
            } else {
                scopeM164984i.m165191h().m165039a("Fragment '" + fragment + "' can't be linked to parent activity scope");
            }
        }
        return scopeM164984i;
    }

    /* JADX INFO: renamed from: b */
    public static final Lazy m164882b(final Fragment fragment, final boolean z2) {
        Intrinsics.m151744j(fragment, "<this>");
        return LazyKt.m150666b(new Function0<Scope>() { // from class: org.koin.androidx.scope.FragmentExtKt$fragmentScope$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Scope invoke() {
                return FragmentExtKt.m164881a(fragment, z2);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Lazy m164883c(Fragment fragment, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        return m164882b(fragment, z2);
    }
}
