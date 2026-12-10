package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.P */
/* JADX INFO: loaded from: classes13.dex */
public class C20218P {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f145847a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20003G9 f145848b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final String f145849c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20416Wn f145850d;

    public C20218P(@NonNull Context context, @NonNull C20003G9 c20003g9) {
        this(context, c20003g9, context.getPackageName(), new C20416Wn());
    }

    @VisibleForTesting
    C20218P(@NonNull Context context, @NonNull C20003G9 c20003g9, @NonNull String str, @NonNull C20416Wn c20416Wn) {
        this.f145847a = context;
        this.f145848b = c20003g9;
        this.f145849c = str;
        this.f145850d = c20416Wn;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NonNull
    /* JADX INFO: renamed from: a */
    public List<String> m130899a() {
        Signature[] apkContentsSigners;
        String strReplaceAll;
        List<String> listM130350g = this.f145848b.m130350g();
        boolean zIsEmpty = listM130350g.isEmpty();
        List<String> list = listM130350g;
        if (zIsEmpty) {
            ArrayList arrayList = new ArrayList();
            try {
                if (C20345U2.m131417a(28)) {
                    SigningInfo signingInfo = this.f145850d.m131579b(this.f145847a, this.f145849c, 134217728).signingInfo;
                    apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                } else {
                    apkContentsSigners = this.f145850d.m131579b(this.f145847a, this.f145849c, 64).signatures;
                }
                if (apkContentsSigners != null) {
                    for (Signature signature : apkContentsSigners) {
                        try {
                            strReplaceAll = C20196O2.m130862a(MessageDigest.getInstance("SHA1").digest(signature.toByteArray())).toUpperCase(Locale.US).replaceAll("(.{2})(?=.+)", "$1:");
                        } catch (Throwable unused) {
                            strReplaceAll = null;
                        }
                        if (strReplaceAll != null) {
                            arrayList.add(strReplaceAll);
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
            Collections.sort(arrayList);
            boolean zIsEmpty2 = arrayList.isEmpty();
            list = arrayList;
            if (!zIsEmpty2) {
                this.f145848b.m130340a(arrayList).m130433c();
                list = arrayList;
            }
        }
        return list;
    }
}
