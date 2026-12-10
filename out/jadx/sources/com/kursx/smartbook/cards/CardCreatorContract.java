package com.kursx.smartbook.cards;

import android.content.Context;
import android.content.Intent;
import androidx.view.result.contract.ActivityResultContract;
import com.kursx.smartbook.shared.dto.CardCreatorContractDto;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/cards/CardCreatorContract;", "Landroidx/activity/result/contract/ActivityResultContract;", "Lcom/kursx/smartbook/shared/dto/CardCreatorContractDto;", "", "", "recolor", "<init>", "(Z)V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lcom/kursx/smartbook/shared/dto/CardCreatorContractDto;)Landroid/content/Intent;", "", "resultCode", "intent", "e", "(ILandroid/content/Intent;)Ljava/lang/String;", "a", "Z", "cards_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class CardCreatorContract extends ActivityResultContract<CardCreatorContractDto, String> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean recolor;

    public CardCreatorContract(boolean z2) {
        this.recolor = z2;
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo417a(Context context, CardCreatorContractDto input) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(input, "input");
        Intent intent = new Intent(context, (Class<?>) WordCreatingActivity.class);
        intent.putExtra("LANG_EXTRA", input.getLanguage());
        intent.putExtra("TEXT", input.getWord());
        WordCreatingKit wordCreatingKitM100709a = WordCreatingKit.INSTANCE.m100709a(context, input);
        if (wordCreatingKitM100709a != null) {
            intent.putExtra("WORD_WITH_TRANSLATIONS_EXTRA", wordCreatingKitM100709a);
        }
        String bookName = input.getBookName();
        if (bookName != null) {
            intent.putExtra("BOOK_EXTRA", bookName);
        }
        String chapterName = input.getChapterName();
        if (chapterName != null) {
            intent.putExtra("CHAPTER_EXTRA", chapterName);
        }
        String wordContext = input.getWordContext();
        if (wordContext != null) {
            intent.putExtra("CONTEXT_EXTRA", wordContext);
        }
        if (this.recolor) {
            intent.putExtra("RECOLOR", true);
        }
        return intent;
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String mo418c(int resultCode, Intent intent) {
        if (resultCode != -1 || intent == null) {
            return null;
        }
        return intent.getStringExtra("TEXT");
    }
}
