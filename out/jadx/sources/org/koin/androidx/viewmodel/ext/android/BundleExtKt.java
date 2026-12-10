package org.koin.androidx.viewmodel.ext.android;

import android.os.Bundle;
import androidx.p504lifecycle.SavedStateHandleSupport;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p504lifecycle.viewmodel.MutableCreationExtras;
import androidx.p509savedstate.SavedStateRegistryOwner;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Landroid/os/Bundle;", "Landroidx/lifecycle/ViewModelStoreOwner;", "viewModelStoreOwner", "Landroidx/lifecycle/viewmodel/CreationExtras;", "a", "(Landroid/os/Bundle;Landroidx/lifecycle/ViewModelStoreOwner;)Landroidx/lifecycle/viewmodel/CreationExtras;", "koin-android_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class BundleExtKt {
    /* JADX INFO: renamed from: a */
    public static final CreationExtras m164950a(Bundle bundle, ViewModelStoreOwner viewModelStoreOwner) {
        Object objM150685b;
        Intrinsics.m151744j(bundle, "<this>");
        Intrinsics.m151744j(viewModelStoreOwner, "viewModelStoreOwner");
        if (bundle.keySet().isEmpty()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(null, 1, null);
            mutableCreationExtras.m31557c(SavedStateHandleSupport.f38328c, bundle);
            mutableCreationExtras.m31557c(SavedStateHandleSupport.f38327b, viewModelStoreOwner);
            mutableCreationExtras.m31557c(SavedStateHandleSupport.f38326a, (SavedStateRegistryOwner) viewModelStoreOwner);
            objM150685b = Result.m150685b(mutableCreationExtras);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        return (CreationExtras) (Result.m150690g(objM150685b) ? null : objM150685b);
    }
}
