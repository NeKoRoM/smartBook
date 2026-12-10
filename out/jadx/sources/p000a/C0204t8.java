package p000a;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import zone.bi.mobile.sdk.BmsSdk;
import zone.bi.mobile.sdk.BmsSdkBuilder;
import zone.bi.mobile.sdk.BmsSdkDependencies;
import zone.bi.mobile.sdk.BmsSdkInitListener;

/* JADX INFO: renamed from: a.t8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0204t8 implements BmsSdkInitListener {

    /* JADX INFO: renamed from: a */
    public final BmsSdk f1070a;

    public C0204t8(Context context, C0044d9 settings, BmsSdkDependencies dependencies) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(settings, "settings");
        Intrinsics.m151744j(dependencies, "dependencies");
        BmsSdk bmsSdkCreate = new BmsSdkBuilder(context, settings, dependencies).setSdkInitListener(this).create();
        Intrinsics.m151743i(bmsSdkCreate, "BmsSdkBuilder(context, s…itListener(this).create()");
        this.f1070a = bmsSdkCreate;
    }
}
