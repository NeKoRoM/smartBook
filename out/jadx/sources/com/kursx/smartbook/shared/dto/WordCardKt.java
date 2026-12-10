package com.kursx.smartbook.shared.dto;

import android.content.Context;
import com.kursx.smartbook.shared.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/WordCard;", "Landroid/content/Context;", "context", "", "a", "(Lcom/kursx/smartbook/shared/dto/WordCard;Landroid/content/Context;)Ljava/lang/String;", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class WordCardKt {
    /* JADX INFO: renamed from: a */
    public static final String m108693a(WordCard wordCard, Context context) {
        Intrinsics.m151744j(wordCard, "<this>");
        Intrinsics.m151744j(context, "context");
        String str = context.getResources().getStringArray(R.array.f117415d)[wordCard.getPartOfSpeechIndex()];
        Intrinsics.m151743i(str, "get(...)");
        return str;
    }
}
