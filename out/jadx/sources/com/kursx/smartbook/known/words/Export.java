package com.kursx.smartbook.known.words;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.files.FileExtensionsKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.FilesKt;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/known/words/Export;", "", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", "language", "data", "", "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/app/Activity;", "known_words_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Export {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Activity activity;

    public Export(Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.activity = activity;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m103690a(String str, String str2, Continuation continuation) {
        Export$export$1 export$export$1;
        Export export;
        Activity activity;
        Intent intent;
        Context context;
        if (continuation instanceof Export$export$1) {
            export$export$1 = (Export$export$1) continuation;
            int i3 = export$export$1.f110659q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                export$export$1.f110659q = i3 - Integer.MIN_VALUE;
            } else {
                export$export$1 = new Export$export$1(this, continuation);
            }
        } else {
            export$export$1 = new Export$export$1(this, continuation);
        }
        Object objM109983a = export$export$1.f110657o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = export$export$1.f110659q;
        if (i4 == 0) {
            ResultKt.m150695b(objM109983a);
            File externalCacheDir = this.activity.getExternalCacheDir();
            if (externalCacheDir == null) {
                externalCacheDir = this.activity.getCacheDir();
            } else {
                if (!externalCacheDir.exists() && !externalCacheDir.mkdirs()) {
                    externalCacheDir = null;
                }
                if (externalCacheDir == null) {
                    externalCacheDir = this.activity.getCacheDir();
                }
            }
            File file = new File(externalCacheDir, str + ".txt");
            FilesKt.m151506l(file, str2, null, 2, null);
            Uri uriM101104a = FileExtensionsKt.m101104a(file, this.activity);
            try {
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.STREAM", uriM101104a);
                Activity activity2 = this.activity;
                export$export$1.f110654l = this;
                export$export$1.f110655m = activity2;
                export$export$1.f110656n = intent2;
                export$export$1.f110659q = 1;
                objM109983a = StringResKt.m109983a(StringRes.choose_program, new Object[0], export$export$1);
                if (objM109983a == objF) {
                    return objF;
                }
                export = this;
                activity = activity2;
                intent = intent2;
            } catch (ActivityNotFoundException unused) {
                export = this;
                context = export.activity;
                export$export$1.f110654l = context;
                export$export$1.f110655m = null;
                export$export$1.f110656n = null;
                export$export$1.f110659q = 2;
                objM109983a = StringResKt.m109983a(StringRes.application_not_found, new Object[0], export$export$1);
                if (objM109983a == objF) {
                    return objF;
                }
                ContextExtensionsKt.m101034f(context, (String) objM109983a, 0, 2, null);
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = (Context) export$export$1.f110654l;
                ResultKt.m150695b(objM109983a);
                ContextExtensionsKt.m101034f(context, (String) objM109983a, 0, 2, null);
                return Unit.f175455a;
            }
            intent = (Intent) export$export$1.f110656n;
            activity = (Activity) export$export$1.f110655m;
            export = (Export) export$export$1.f110654l;
            try {
                ResultKt.m150695b(objM109983a);
            } catch (ActivityNotFoundException unused2) {
                context = export.activity;
                export$export$1.f110654l = context;
                export$export$1.f110655m = null;
                export$export$1.f110656n = null;
                export$export$1.f110659q = 2;
                objM109983a = StringResKt.m109983a(StringRes.application_not_found, new Object[0], export$export$1);
                if (objM109983a == objF) {
                    return objF;
                }
                ContextExtensionsKt.m101034f(context, (String) objM109983a, 0, 2, null);
            }
        }
        activity.startActivity(Intent.createChooser(intent, (CharSequence) objM109983a));
        return Unit.f175455a;
    }
}
