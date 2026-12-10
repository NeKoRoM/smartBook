package com.kursx.smartbook.shared.model;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.gson.annotations.SerializedName;
import com.json.C13832nb;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.kursx.smartbook.shared.model.SB */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000fJ\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\bR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u001a\u0010\u001e\u001a\u00020\u00068\u0006X\u0087D¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\bR\u001a\u0010 \u001a\u00020\u00068\u0006X\u0087D¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\bR$\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\b\"\u0004\b$\u0010%R\"\u0010&\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010%R\u0016\u0010)\u001a\u0004\u0018\u00010\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001bR\u001a\u0010+\u001a\u00020*8\u0006X\u0087D¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u00106\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b6\u00107R.\u0010;\u001a\u0016\u0012\u0004\u0012\u000209\u0018\u000108j\n\u0012\u0004\u0012\u000209\u0018\u0001`:8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\"\u0010?\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010\u001b\u001a\u0004\b@\u0010\b\"\u0004\bA\u0010%R\"\u0010B\u001a\u00020/8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u00101\u001a\u0004\bC\u00103\"\u0004\bD\u00105¨\u0006E"}, m150671d2 = {"Lcom/kursx/smartbook/shared/model/SB;", "", "", "size", "<init>", "(I)V", "", "o", "()Ljava/lang/String;", "w", "Lcom/kursx/smartbook/entities/Direction;", "a", "()Lcom/kursx/smartbook/entities/Direction;", "interfaceLang", "c", "(Ljava/lang/String;)Ljava/lang/String;", "h", "", "Lcom/kursx/smartbook/shared/model/Lang;", "i", "()Ljava/util/List;", "l", "toString", "I", C13832nb.f102296q, "()I", AppLovinEventTypes.USER_COMPLETED_LEVEL, "Ljava/lang/String;", "j", "direction", "name", CampaignEx.JSON_KEY_AD_K, "author", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "config", "e", "r", "(Ljava/lang/String;)V", "hash", "g", "t", "thumbnail", "", "version", "F", TtmlNode.TAG_P, "()F", "", "isWrapped", "Z", CampaignEx.JSON_KEY_AD_Q, "()Z", "v", "(Z)V", "langs", "Ljava/util/List;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/shared/model/Chapter;", "Lkotlin/collections/ArrayList;", "chapters", "Ljava/util/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/ArrayList;", "filename", "f", "s", "premium", "m", "u", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class C15665SB {

    @SerializedName("author")
    @NotNull
    private final String author;

    @SerializedName("chapters")
    @Nullable
    private final ArrayList<Chapter> chapters;

    @SerializedName("config")
    @Nullable
    private String config;

    @SerializedName("direction")
    @Nullable
    private final String direction;

    @SerializedName("filename")
    @NotNull
    private String filename;

    @SerializedName("hash")
    @NotNull
    private String hash;

    @SerializedName("wrapped")
    private boolean isWrapped;

    @SerializedName("langs")
    @Nullable
    private List<Lang> langs;

    @SerializedName(AppLovinEventTypes.USER_COMPLETED_LEVEL)
    @Nullable
    private final String level;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("premium")
    private boolean premium;

    @SerializedName("size")
    private final int size;

    @SerializedName("thumbnail")
    @Nullable
    private final String thumbnail;

    @SerializedName("version")
    private final float version;

    public C15665SB() {
        this(0, 1, null);
    }

    public C15665SB(int i3) {
        this.size = i3;
        this.name = "";
        this.author = "";
        this.hash = "";
        this.filename = "";
    }

    public /* synthetic */ C15665SB(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: a */
    public final Direction m108860a() {
        String str = this.direction;
        String str2 = "en-ru";
        if (str != null) {
            if (!StringsKt.m158007W(str, "-", false, 2, null)) {
                str = "en-ru";
            }
            str2 = str;
        }
        return new Direction(str2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* JADX INFO: renamed from: c */
    public final String m108862c(String interfaceLang) {
        String author;
        String author2;
        Intrinsics.m151744j(interfaceLang, "interfaceLang");
        List<Lang> listM108868i = m108868i();
        if (listM108868i.isEmpty()) {
            return this.author;
        }
        for (Lang lang : listM108868i) {
            if (Intrinsics.m151739e(lang.getLang(), interfaceLang) && (author2 = lang.getAuthor()) != null && author2.length() > 0) {
                String author3 = lang.getAuthor();
                Intrinsics.m151741g(author3);
                return author3;
            }
        }
        for (Lang lang2 : listM108868i) {
            if (Intrinsics.m151739e(lang2.getLang(), "en") && (author = lang2.getAuthor()) != null && author.length() > 0) {
                String author4 = lang2.getAuthor();
                Intrinsics.m151741g(author4);
                return author4;
            }
        }
        if (this.author.length() > 0) {
            return this.author;
        }
        String author5 = ((Lang) listM108868i.get(0)).getAuthor();
        return author5 == null ? "" : author5;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ArrayList getChapters() {
        return this.chapters;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getFilename() {
        return this.filename;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getHash() {
        return this.hash;
    }

    /* JADX INFO: renamed from: h */
    public final String m108867h(String interfaceLang) {
        String name;
        String name2;
        Intrinsics.m151744j(interfaceLang, "interfaceLang");
        List<Lang> listM108868i = m108868i();
        if (listM108868i.isEmpty()) {
            try {
                return StringsKt.m158044o1(this.name).toString();
            } catch (Exception unused) {
                return StringExtensionsKt.m108767f(StringsKt.m157963J(m108871l(), "_", " ", false, 4, null));
            }
        }
        for (Lang lang : listM108868i) {
            if (Intrinsics.m151739e(lang.getLang(), interfaceLang) && (name2 = lang.getName()) != null && name2.length() > 0) {
                String name3 = lang.getName();
                Intrinsics.m151741g(name3);
                return name3;
            }
        }
        for (Lang lang2 : listM108868i) {
            if (Intrinsics.m151739e(lang2.getLang(), "en") && (name = lang2.getName()) != null && name.length() > 0) {
                String name4 = lang2.getName();
                Intrinsics.m151741g(name4);
                return name4;
            }
        }
        if (this.name.length() > 0) {
            return this.name;
        }
        String name5 = ((Lang) listM108868i.get(0)).getName();
        return name5 == null ? "" : name5;
    }

    /* JADX INFO: renamed from: i */
    public final List m108868i() {
        List<Lang> list = this.langs;
        return list == null ? new ArrayList() : list;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: l */
    public final String m108871l() {
        return (String) StringsKt.m157995O0(this.filename, new String[]{"."}, false, 0, 6, null).get(0);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getPremium() {
        return this.premium;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: o */
    public String mo100357o() {
        String str = this.thumbnail;
        Intrinsics.m151741g(str);
        return str;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final float getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsWrapped() {
        return this.isWrapped;
    }

    /* JADX INFO: renamed from: r */
    public final void m108876r(String str) {
        this.config = str;
    }

    /* JADX INFO: renamed from: s */
    public final void m108877s(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.filename = str;
    }

    /* JADX INFO: renamed from: t */
    public final void m108878t(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.hash = str;
    }

    public String toString() {
        return m108860a().getValue() + " " + this.name + " " + this.author + " " + hashCode();
    }

    /* JADX INFO: renamed from: u */
    public final void m108879u(boolean z2) {
        this.premium = z2;
    }

    /* JADX INFO: renamed from: v */
    public final void m108880v(boolean z2) {
        this.isWrapped = z2;
    }

    /* JADX INFO: renamed from: w */
    public final String m108881w() {
        String str = this.thumbnail;
        Intrinsics.m151741g(str);
        return str;
    }
}
