package com.kursx.smartbook.translation.google;

import com.kursx.smartbook.translation.adapter.BodyItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/translation/google/SynonymItem;", "Lcom/kursx/smartbook/translation/adapter/BodyItem;", "", "synonym", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SynonymItem implements BodyItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String synonym;

    public SynonymItem(String synonym) {
        Intrinsics.m151744j(synonym, "synonym");
        this.synonym = synonym;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSynonym() {
        return this.synonym;
    }
}
