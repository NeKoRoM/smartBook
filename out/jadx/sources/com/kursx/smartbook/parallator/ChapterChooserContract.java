package com.kursx.smartbook.parallator;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.view.result.contract.ActivityResultContract;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/ChapterChooserContract;", "Landroidx/activity/result/contract/ActivityResultContract;", "", "", "Lkotlin/Pair;", "Landroid/net/Uri;", "<init>", "()V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;I)Landroid/content/Intent;", "resultCode", "intent", "e", "(ILandroid/content/Intent;)Ljava/util/List;", "a", "Ljava/lang/Integer;", C14170v8.h.f104147L, "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChapterChooserContract extends ActivityResultContract<Integer, List<? extends Pair<? extends Integer, ? extends Uri>>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Integer position;

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Intent mo417a(Context context, Object obj) {
        return m104698d(context, ((Number) obj).intValue());
    }

    /* JADX INFO: renamed from: d */
    public Intent m104698d(Context context, int input) {
        Intrinsics.m151744j(context, "context");
        this.position = Integer.valueOf(input);
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        intent.setType("text/plain");
        intent.addCategory("android.intent.category.OPENABLE");
        return intent;
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public List mo418c(int resultCode, Intent intent) {
        if (resultCode == -1 && this.position != null) {
            ClipData clipData = intent != null ? intent.getClipData() : null;
            if (clipData != null && this.position != null) {
                ArrayList arrayList = new ArrayList();
                int itemCount = clipData.getItemCount();
                for (int i3 = 0; i3 < itemCount; i3++) {
                    Uri uri = clipData.getItemAt(i3).getUri();
                    Integer num = this.position;
                    Intrinsics.m151741g(num);
                    arrayList.add(TuplesKt.m150704a(Integer.valueOf(num.intValue() + i3), uri));
                }
                return arrayList;
            }
            Uri data = intent != null ? intent.getData() : null;
            Integer num2 = this.position;
            if (data != null && num2 != null) {
                return CollectionsKt.m151033e(TuplesKt.m150704a(Integer.valueOf(num2.intValue()), data));
            }
        }
        return CollectionsKt.m151042n();
    }
}
