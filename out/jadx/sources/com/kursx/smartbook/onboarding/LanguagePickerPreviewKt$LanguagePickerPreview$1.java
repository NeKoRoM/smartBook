package com.kursx.smartbook.onboarding;

import com.json.C14170v8;
import com.kursx.smartbook.strings.LanguageString;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0006j\b\u0012\u0004\u0012\u00020\u0002`\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"com/kursx/smartbook/onboarding/LanguagePickerPreviewKt$LanguagePickerPreview$1", "Lcom/kursx/smartbook/strings/LanguageString;", "", C14170v8.h.f104159W, "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getKeys", "()Ljava/util/ArrayList;", "keys", "onboarding_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class LanguagePickerPreviewKt$LanguagePickerPreview$1 implements LanguageString {
    @Override // com.kursx.smartbook.strings.LanguageString
    /* JADX INFO: renamed from: a */
    public String mo104507a(String key) {
        Intrinsics.m151744j(key, "key");
        return key;
    }

    @Override // com.kursx.smartbook.strings.LanguageString
    public ArrayList getKeys() {
        return CollectionsKt.m151036h("en", "ru", "es");
    }
}
