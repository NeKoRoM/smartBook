package androidx.p507navigation.fragment;

import androidx.fragment.app.Fragment;
import androidx.p507navigation.NavController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/fragment/app/Fragment;", "Landroidx/navigation/NavController;", "a", "(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;", "navigation-fragment_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FragmentKt {
    /* JADX INFO: renamed from: a */
    public static final NavController m39021a(Fragment fragment) {
        Intrinsics.m151744j(fragment, "<this>");
        return NavHostFragment.INSTANCE.m39061c(fragment);
    }
}
