package androidx.content;

import com.json.C13474fc;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.datastore.DataStoreFile, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Landroid/content/Context;", "", C13474fc.c.f100190b, "Ljava/io/File;", "a", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "datastore_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@JvmName
public final class Context {
    /* JADX INFO: renamed from: a */
    public static final File m28952a(android.content.Context context, String fileName) {
        Intrinsics.m151744j(context, "<this>");
        Intrinsics.m151744j(fileName, "fileName");
        return new File(context.getApplicationContext().getFilesDir(), Intrinsics.m151753s("datastore/", fileName));
    }
}
