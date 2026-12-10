package com.kursx.smartbook.p211db.table;

import com.google.gson.annotations.SerializedName;
import com.json.C12918ad;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.shared.model.Lang;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u0000 \u00102\u00020\u0001:\u0001\u001cB)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u000e¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/db/table/LangEntity;", "Lcom/kursx/smartbook/db/model/BaseEntity;", "", C12918ad.f95477p, "name", "author", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kursx/smartbook/shared/model/Lang;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "(Lcom/kursx/smartbook/shared/model/Lang;Lcom/kursx/smartbook/db/table/BookEntity;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setLang", "(Ljava/lang/String;)V", "getName", "f", "a", "setAuthor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/table/BookEntity;", "()Lcom/kursx/smartbook/db/table/BookEntity;", "e", "Companion", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class LangEntity extends BaseEntity {

    @SerializedName("author")
    @Nullable
    private String author;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private BookEntity bookEntity;

    @SerializedName(C12918ad.f95477p)
    @NotNull
    private String lang;

    @SerializedName("name")
    @Nullable
    private String name;

    public LangEntity() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LangEntity(Lang lang, BookEntity bookEntity) {
        this(lang.getLang(), lang.getName(), lang.getAuthor());
        Intrinsics.m151744j(lang, "lang");
        this.bookEntity = bookEntity;
    }

    public LangEntity(String lang, String str, String str2) {
        Intrinsics.m151744j(lang, "lang");
        this.lang = lang;
        this.name = str;
        this.author = str2;
    }

    public /* synthetic */ LangEntity(String str, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "en" : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final BookEntity getBookEntity() {
        return this.bookEntity;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    /* JADX INFO: renamed from: d */
    public final void m101777d(BookEntity bookEntity) {
        this.bookEntity = bookEntity;
    }

    /* JADX INFO: renamed from: e */
    public final void m101778e(BookEntity bookEntity) {
        this.bookEntity = bookEntity;
    }

    /* JADX INFO: renamed from: f */
    public final void m101779f(String str) {
        this.name = str;
    }

    public final String getName() {
        return this.name;
    }
}
