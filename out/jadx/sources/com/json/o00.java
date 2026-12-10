package com.json;

import com.json.sdk.utils.IronSourceStorageUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class o00 {
    /* JADX INFO: renamed from: a */
    public static boolean m97182a(InterfaceC14016sa interfaceC14016sa) {
        return interfaceC14016sa.mo93782j().exists();
    }

    /* JADX INFO: renamed from: b */
    public static void m97183b(InterfaceC14016sa interfaceC14016sa) {
        interfaceC14016sa.mo93783k().mo94219a(interfaceC14016sa);
        if (interfaceC14016sa.mo93782j().exists()) {
            IronSourceStorageUtils.deleteFile(interfaceC14016sa.mo93782j());
        }
        try {
            interfaceC14016sa.mo93783k().mo94221a(interfaceC14016sa.mo93782j(), interfaceC14016sa.mo93779c().value(), 5, 5);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            Function1 function1Mo93781i = interfaceC14016sa.mo93781i();
            Result.Companion companion = Result.INSTANCE;
            function1Mo93781i.invoke(Result.m150684a(Result.m150685b(ResultKt.m150694a(e3))));
        }
    }
}
