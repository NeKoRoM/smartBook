package com.kursx.smartbook.p211db.model;

import com.json.C13832nb;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u001f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0002\u0010\tB'\b\u0016\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0002\u0010\rR\u0014\u0010\u000e\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/db/model/RuWord;", "Lcom/kursx/smartbook/db/model/Word;", "<init>", "()V", "SDNotation", "Lcom/kursx/smartbook/db/model/SDNotation;", "tags", "", "", "(Lcom/kursx/smartbook/db/model/SDNotation;Ljava/util/List;)V", "word", "partOfSpeech", "", "(Ljava/lang/String;ILjava/util/List;)V", C13832nb.f102275Q, "getTable", "()Ljava/lang/String;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class RuWord extends Word {
    public RuWord() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RuWord(@NotNull SDNotation SDNotation, @NotNull List<String> tags) {
        super(SDNotation.getRussian(), SDNotation.getPartOfSpeech(), tags);
        Intrinsics.m151744j(SDNotation, "SDNotation");
        Intrinsics.m151744j(tags, "tags");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RuWord(@NotNull String word, int i3, @NotNull List<String> tags) {
        super(word, i3, tags);
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(tags, "tags");
    }

    @Override // com.kursx.smartbook.p211db.model.Word
    @NotNull
    public String getTable() {
        return "ruword";
    }
}
