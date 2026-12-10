package com.kursx.smartbook.export;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.json.C14170v8;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.files.FileExtensionsKt;
import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u0013\"\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u0011¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/export/Export;", "", "<init>", "()V", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "ankiApi", "", "Lcom/kursx/smartbook/db/model/EnWord;", "words", "", "h", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/export/anki/AnkiApi;Ljava/util/List;)V", "", "encoding", "j", "(Landroidx/fragment/app/FragmentActivity;Ljava/util/List;Ljava/lang/String;)V", "separator", "", "args", "e", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "Ljava/io/File;", C14170v8.h.f104164b, "Landroid/content/Context;", "context", "g", "(Ljava/io/File;Landroid/content/Context;)V", "l", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Export {

    /* JADX INFO: renamed from: a */
    public static final Export f109164a = new Export();

    private Export() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final CharSequence m102641f(String it) {
        Intrinsics.m151744j(it, "it");
        return StringsKt.m157963J(StringsKt.m157963J(it, "\n", "\\", false, 4, null), "\"", "\"\"", false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m102642i(FragmentActivity fragmentActivity, Result result) throws Throwable {
        Object value = result.getValue();
        if (Result.m150691i(value)) {
            String str = (String) value;
            ContextExtensionsKt.m101034f(fragmentActivity, str, 0, 2, null);
            Toast.makeText(fragmentActivity, str, 0).show();
        }
        Throwable thM150688e = Result.m150688e(value);
        if (thM150688e == null) {
            return Unit.f175455a;
        }
        throw thM150688e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m102643k(FragmentActivity fragmentActivity, Result result) throws Throwable {
        Object value = result.getValue();
        if (Result.m150691i(value)) {
            f109164a.m102646g((File) value, fragmentActivity);
        }
        Throwable thM150688e = Result.m150688e(value);
        if (thM150688e == null) {
            return Unit.f175455a;
        }
        throw thM150688e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m102644m(FragmentActivity fragmentActivity, Result result) throws Throwable {
        Object value = result.getValue();
        if (Result.m150691i(value)) {
            f109164a.m102646g((File) value, fragmentActivity);
        }
        Throwable thM150688e = Result.m150688e(value);
        if (thM150688e == null) {
            return Unit.f175455a;
        }
        throw thM150688e;
    }

    /* JADX INFO: renamed from: e */
    public final String m102645e(String separator, String... args) {
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(args, "args");
        return "\"" + ArraysKt.m150946M0(args, "\"" + separator + "\"", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.export.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Export.m102641f((String) obj);
            }
        }, 30, null) + "\"";
    }

    /* JADX INFO: renamed from: g */
    public final void m102646g(File file, Context context) {
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(context, "context");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.STREAM", FileExtensionsKt.m101104a(file, context));
        context.startActivity(Intent.createChooser(intent, context.getString(com.kursx.smartbook.shared.R.string.f117675Y)));
    }

    /* JADX INFO: renamed from: h */
    public final void m102647h(final FragmentActivity activity, AnkiApi ankiApi, List words) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(ankiApi, "ankiApi");
        Intrinsics.m151744j(words, "words");
        ActivityExtensionsKt.m108695b(activity, new Export$toAnki$1(ankiApi, activity, words, null), new Function1() { // from class: com.kursx.smartbook.export.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Export.m102642i(activity, (Result) obj);
            }
        }, true);
    }

    /* JADX INFO: renamed from: j */
    public final void m102648j(final FragmentActivity activity, List words, String encoding) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(words, "words");
        Intrinsics.m151744j(encoding, "encoding");
        ActivityExtensionsKt.m108695b(activity, new Export$toCSV$1(words, activity, encoding, null), new Function1() { // from class: com.kursx.smartbook.export.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Export.m102643k(activity, (Result) obj);
            }
        }, true);
    }

    /* JADX INFO: renamed from: l */
    public final void m102649l(final FragmentActivity activity, List words, String encoding) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(words, "words");
        Intrinsics.m151744j(encoding, "encoding");
        ActivityExtensionsKt.m108695b(activity, new Export$toTxt$1(words, activity, encoding, null), new Function1() { // from class: com.kursx.smartbook.export.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Export.m102644m(activity, (Result) obj);
            }
        }, true);
    }
}
