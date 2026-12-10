package ru.yoomoney.sdk.kassa.payments.extensions;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.provider.Settings;
import android.util.Base64;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.extensions.e */
/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class C27264e {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.extensions.e$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a extends Lambda implements Function1<ResolveInfo, ActivityInfo> {

        /* JADX INFO: renamed from: g */
        public static final a f192602g = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((ResolveInfo) obj).activityInfo;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final ActivityInfo m166998a(Context context, Intent intent) {
        Object next;
        Intrinsics.m151744j(context, "<this>");
        Intrinsics.m151744j(intent, "intent");
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        List<ResolveInfo> listQueryIntentActivities = applicationContext.getPackageManager().queryIntentActivities(intent, 128);
        Intrinsics.m151743i(listQueryIntentActivities, "applicationContext.packa…Activities(intent, flags)");
        Iterator f182958a = SequencesKt.m157796D(CollectionsKt.m151120g0(listQueryIntentActivities), a.f192602g).getF182958a();
        while (f182958a.hasNext()) {
            next = f182958a.next();
            if (Intrinsics.m151739e(packageName, ((ActivityInfo) next).packageName)) {
                return (ActivityInfo) next;
            }
        }
        next = null;
        return (ActivityInfo) next;
    }

    /* JADX INFO: renamed from: b */
    public static final String m166999b(Context context) {
        Intrinsics.m151744j(context, "<this>");
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        Intrinsics.m151743i(string, "getString(contentResolve…ttings.Secure.ANDROID_ID)");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static final String m167000c(Context context) {
        Intrinsics.m151744j(context, "<this>");
        Intrinsics.m151744j(context, "<this>");
        Intrinsics.m151744j(context, "<this>");
        Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
        if (signatureArr == null) {
            signatureArr = new Signature[0];
        }
        ArrayList arrayList = new ArrayList(signatureArr.length);
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("Check failed.");
        }
        Iterator it = arrayList.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((byte[]) it.next()).length;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            byteBufferAllocate = byteBufferAllocate.put((byte[]) it2.next());
        }
        byte[] data = byteBufferAllocate.array();
        Intrinsics.m151743i(data, "fingerprint.array()");
        Intrinsics.m151744j(data, "data");
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(data);
        Intrinsics.m151743i(bArrDigest, "getInstance(\"SHA-256\").digest(data)");
        if (bArrDigest.length == 0) {
            bArrDigest = null;
        }
        String strEncodeToString = bArrDigest != null ? Base64.encodeToString(bArrDigest, 0) : null;
        return strEncodeToString == null ? "unknown" : strEncodeToString;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m167001d(Context context) {
        Intrinsics.m151744j(context, "<this>");
        return context.getResources().getBoolean(R.bool.f191128a);
    }
}
