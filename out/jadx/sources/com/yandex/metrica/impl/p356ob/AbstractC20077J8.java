package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.p400io.FilesKt;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J8 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC20077J8 {

    /* JADX INFO: renamed from: a */
    private JSONObject f145457a;

    /* JADX INFO: renamed from: b */
    private final Context f145458b;

    /* JADX INFO: renamed from: c */
    private final String f145459c;

    /* JADX INFO: renamed from: d */
    private final C20119L0 f145460d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J8$a */
    static final class a extends Lambda implements Function1<String, Boolean> {
        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Object invoke(Object obj) {
            return Boolean.valueOf(!AbstractC20077J8.this.mo130407a().contains((String) obj));
        }
    }

    public AbstractC20077J8(@NotNull Context context, @NotNull String str, @NotNull C20119L0 c20119l0) {
        this.f145458b = context;
        this.f145459c = str;
        this.f145460d = c20119l0;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    protected abstract Set<String> mo130407a();

    @WorkerThread
    /* JADX INFO: renamed from: a */
    protected final synchronized void m130596a(@NotNull JSONObject jSONObject) {
        try {
            File fileM130675a = this.f145460d.m130675a(this.f145458b, this.f145459c);
            if (fileM130675a != null) {
                String string = jSONObject.toString();
                Intrinsics.m151743i(string, "contents.toString()");
                FilesKt.m151506l(fileM130675a, string, null, 2, null);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:20:0x0058, B:21:0x005a, B:23:0x005e, B:18:0x004d, B:19:0x0053, B:5:0x0005, B:7:0x0013, B:11:0x001e, B:12:0x003b, B:14:0x0041), top: B:28:0x0001, inners: #3 }] */
    @WorkerThread
    @NotNull
    /* JADX INFO: renamed from: b */
    protected final synchronized JSONObject m130597b() {
        JSONObject jSONObject;
        String strI;
        JSONObject jSONObject2;
        if (this.f145457a == null) {
            try {
                File fileM130675a = this.f145460d.m130675a(this.f145458b, this.f145459c);
                if (fileM130675a == null || (strI = FilesKt.m151503i(fileM130675a, null, 1, null)) == null) {
                    strI = JsonUtils.EMPTY_JSON;
                }
                jSONObject = new JSONObject(strI);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.m151743i(itKeys, "json.keys()");
                Iterator it = SequencesKt.m157815r(SequencesKt.m157779c(itKeys), new a()).getF180295a();
                while (it.hasNext()) {
                    jSONObject.remove((String) it.next());
                }
            } catch (FileNotFoundException unused) {
                jSONObject = new JSONObject();
            } catch (Throwable unused2) {
                jSONObject = new JSONObject();
            }
            this.f145457a = jSONObject;
            jSONObject2 = this.f145457a;
            if (jSONObject2 == null) {
                Intrinsics.m151734B("fileContents");
            }
        } else {
            jSONObject2 = this.f145457a;
            if (jSONObject2 == null) {
                Intrinsics.m151734B("fileContents");
            }
        }
        throw th;
        return jSONObject2;
    }
}
