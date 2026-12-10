package com.kursx.smartbook.p211db.table;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.Gson;
import com.json.C13832nb;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.model.BookConfig;
import com.kursx.smartbook.shared.model.ChapterConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 \u00112\u00020\u0001:\u0001xB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B=\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0012J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\u001f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\"¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b)\u0010\u001aJ\u0015\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004¢\u0006\u0004\b-\u0010,J\r\u0010.\u001a\u00020\u0004¢\u0006\u0004\b.\u0010\u0012J\r\u0010/\u001a\u00020\u0004¢\u0006\u0004\b/\u0010\u0012J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u00102R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u00103\u001a\u0004\b4\u0010\u0012\"\u0004\b5\u0010\u001aR$\u00108\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u00103\u001a\u0004\b6\u0010\u0012\"\u0004\b7\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u00103\u001a\u0004\b9\u0010\u0012\"\u0004\b:\u0010\u001aR$\u0010=\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00103\u001a\u0004\b;\u0010\u0012\"\u0004\b<\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00103\u001a\u0004\b?\u0010\u0012\"\u0004\b@\u0010\u001aR\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00103\u001a\u0004\b>\u0010\u0012\"\u0004\bB\u0010\u001aR\"\u0010F\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u00103\u001a\u0004\bD\u0010\u0012\"\u0004\bE\u0010\u001aR\u0018\u0010(\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00103R\"\u0010L\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010)\u001a\u0004\bI\u00102\"\u0004\bJ\u0010KR\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010IR\"\u0010S\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010V\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010)\u001a\u0004\bT\u00102\"\u0004\bU\u0010KR$\u0010]\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R(\u0010d\u001a\b\u0012\u0004\u0012\u00020_0^8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010`\u001a\u0004\bW\u0010a\"\u0004\bb\u0010cR\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00103\u001a\u0004\bG\u0010\u0012\"\u0004\be\u0010\u001aR$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u00103\u001a\u0004\bC\u0010\u0012\"\u0004\bf\u0010\u001aR\"\u0010i\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u00103\u001a\u0004\bg\u0010\u0012\"\u0004\bh\u0010\u001aR\u0011\u0010k\u001a\u0002008F¢\u0006\u0006\u001a\u0004\bj\u00102R\u0011\u0010m\u001a\u0002008F¢\u0006\u0006\u001a\u0004\bl\u00102R\u0011\u0010n\u001a\u0002008F¢\u0006\u0006\u001a\u0004\bH\u00102R\u0011\u0010p\u001a\u0002008F¢\u0006\u0006\u001a\u0004\bo\u00102R\u0011\u0010r\u001a\u0002008F¢\u0006\u0006\u001a\u0004\bq\u00102R\u0011\u0010s\u001a\u0002008F¢\u0006\u0006\u001a\u0004\bN\u00102R\u0011\u0010u\u001a\u0002008F¢\u0006\u0006\u001a\u0004\bt\u00102R\u0011\u0010w\u001a\u0002008F¢\u0006\u0006\u001a\u0004\bv\u00102¨\u0006y"}, m150671d2 = {"Lcom/kursx/smartbook/db/table/BookEntity;", "Lcom/kursx/smartbook/db/model/BaseEntity;", "<init>", "()V", "", "language", "name", "author", "filename", "config", "encoding", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "", "chaptersPath", "e", "(Ljava/util/List;)Ljava/lang/String;", "t", "()Ljava/lang/String;", "z", "Lcom/kursx/smartbook/shared/model/BookConfig;", "f", "()Lcom/kursx/smartbook/shared/model/BookConfig;", "w", "", "N", "(Ljava/lang/String;)V", "M", "(Lcom/kursx/smartbook/shared/model/BookConfig;)V", "u", "(Ljava/util/List;)I", "Lcom/kursx/smartbook/shared/model/ChapterConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;)Lcom/kursx/smartbook/shared/model/ChapterConfig;", "", "c", "()F", "version", "c0", "(F)V", "thumbnail", "Z", "interfaceLang", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/String;", C13832nb.f102296q, "r", "x", "", "B", "()Z", "Ljava/lang/String;", TtmlNode.TAG_P, RequestConfiguration.MAX_AD_CONTENT_RATING_T, "y", "a0", "translation", "getName", "V", CampaignEx.JSON_KEY_AD_Q, "U", AppLovinEventTypes.USER_COMPLETED_LEVEL, "g", "a", "L", "h", "O", "i", "m", "R", "hash", "j", CampaignEx.JSON_KEY_AD_K, "F", "X", "(Z)V", "isPaid", "l", "I", "A", "()I", "b0", "(I)V", "used", "J", "d0", "isWrapped", "o", "Ljava/lang/Boolean;", "s", "()Ljava/lang/Boolean;", "W", "(Ljava/lang/Boolean;)V", "offline", "", "Lcom/kursx/smartbook/db/table/LangEntity;", "Ljava/util/Collection;", "()Ljava/util/Collection;", "S", "(Ljava/util/Collection;)V", "langs", "Q", "P", "v", "Y", "splitter", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "isSB", "H", "isSB2", "hasAuthorsTranslation", "E", "isFB2", "D", "isEpub", "isTxt", "K", "isXML", "C", "isDefault", "Companion", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BookEntity extends BaseEntity {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String language;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String translation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String name;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private String level;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private String author;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private String config;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private String hash;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private String thumbnail;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean isPaid;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private float version;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int used;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean isWrapped;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Boolean offline;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Collection langs;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private String filename;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private String encoding;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private String splitter;

    public BookEntity() {
        this("", "", "", "", "", null, 32, null);
    }

    public BookEntity(String language, String name, String author, String filename, String config, String str) {
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(author, "author");
        Intrinsics.m151744j(filename, "filename");
        Intrinsics.m151744j(config, "config");
        this.hash = "";
        this.splitter = "(\n\n|\r\n\r\n)";
        this.language = language;
        this.name = name;
        this.author = author;
        this.config = config;
        this.filename = filename;
        this.langs = CollectionsKt.m151042n();
        this.encoding = str;
    }

    public /* synthetic */ BookEntity(String str, String str2, String str3, String str4, String str5, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i3 & 32) != 0 ? null : str6);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final int getUsed() {
        return this.used;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m101669B() {
        return (Intrinsics.m151739e(this.config, "") || Intrinsics.m151739e(this.config, "{\"chapters\":[]}")) ? false : true;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m101670C() {
        return Intrinsics.m151739e(this.hash, "default");
    }

    /* JADX INFO: renamed from: D */
    public final boolean m101671D() {
        return StringsKt.m157980z(this.filename, FileExtension.EPUB.getValue(), false, 2, null);
    }

    /* JADX INFO: renamed from: E */
    public final boolean m101672E() {
        return StringsKt.m157980z(this.filename, FileExtension.FB2.getValue(), false, 2, null);
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final boolean getIsPaid() {
        return this.isPaid;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m101674G() {
        return StringsKt.m157980z(this.filename, FileExtension.SB.getValue(), false, 2, null);
    }

    /* JADX INFO: renamed from: H */
    public final boolean m101675H() {
        return StringsKt.m157980z(this.filename, FileExtension.SB2.getValue(), false, 2, null) || this.isWrapped;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m101676I() {
        return StringsKt.m157980z(this.filename, FileExtension.TXT.getValue(), false, 2, null);
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final boolean getIsWrapped() {
        return this.isWrapped;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m101678K() {
        return m101672E() || m101671D();
    }

    /* JADX INFO: renamed from: L */
    public final void m101679L(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.author = str;
    }

    /* JADX INFO: renamed from: M */
    public final void m101680M(BookConfig config) {
        Intrinsics.m151744j(config, "config");
        String strM87090v = new Gson().m87090v(config);
        Intrinsics.m151743i(strM87090v, "toJson(...)");
        m101681N(strM87090v);
    }

    /* JADX INFO: renamed from: N */
    public final void m101681N(String config) {
        Intrinsics.m151744j(config, "config");
        this.config = config;
    }

    /* JADX INFO: renamed from: O */
    public final void m101682O(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.config = str;
    }

    /* JADX INFO: renamed from: P */
    public final void m101683P(String str) {
        this.encoding = str;
    }

    /* JADX INFO: renamed from: Q */
    public final void m101684Q(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.filename = str;
    }

    /* JADX INFO: renamed from: R */
    public final void m101685R(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.hash = str;
    }

    /* JADX INFO: renamed from: S */
    public final void m101686S(Collection collection) {
        Intrinsics.m151744j(collection, "<set-?>");
        this.langs = collection;
    }

    /* JADX INFO: renamed from: T */
    public final void m101687T(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.language = str;
    }

    /* JADX INFO: renamed from: U */
    public final void m101688U(String str) {
        this.level = str;
    }

    /* JADX INFO: renamed from: V */
    public final void m101689V(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.name = str;
    }

    /* JADX INFO: renamed from: W */
    public final void m101690W(Boolean bool) {
        this.offline = bool;
    }

    /* JADX INFO: renamed from: X */
    public final void m101691X(boolean z2) {
        this.isPaid = z2;
    }

    /* JADX INFO: renamed from: Y */
    public final void m101692Y(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.splitter = str;
    }

    /* JADX INFO: renamed from: Z */
    public final void m101693Z(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m101695a0(String str) {
        this.translation = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m101696b(String interfaceLang) {
        String strM101774a;
        String strM101774a2;
        Intrinsics.m151744j(interfaceLang, "interfaceLang");
        if (this.langs.isEmpty()) {
            return this.author;
        }
        for (LangEntity langEntity : this.langs) {
            if (Intrinsics.m151739e(langEntity.getLang(), interfaceLang) && (strM101774a2 = langEntity.getAuthor()) != null && strM101774a2.length() != 0) {
                String strM101774a3 = langEntity.getAuthor();
                Intrinsics.m151741g(strM101774a3);
                return strM101774a3;
            }
        }
        for (LangEntity langEntity2 : this.langs) {
            if (Intrinsics.m151739e(langEntity2.getLang(), "en") && (strM101774a = langEntity2.getAuthor()) != null && strM101774a.length() != 0) {
                String strM101774a4 = langEntity2.getAuthor();
                Intrinsics.m151741g(strM101774a4);
                return strM101774a4;
            }
        }
        if (this.author.length() > 0) {
            return this.author;
        }
        String strM101774a5 = ((LangEntity) CollectionsKt.m151146t0(this.langs)).getAuthor();
        return strM101774a5 == null ? "" : strM101774a5;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m101697b0(int i3) {
        this.used = i3;
    }

    /* JADX INFO: renamed from: c */
    public final float m101698c() {
        float f3 = this.version;
        if (f3 == 1.1d) {
            return 1.91f;
        }
        return f3;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m101699c0(float version) {
        this.version = version;
    }

    /* JADX INFO: renamed from: d */
    public final ChapterConfig m101700d(List chaptersPath) {
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        return m101703f().m108831e(chaptersPath);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m101701d0(boolean z2) {
        this.isWrapped = z2;
    }

    /* JADX INFO: renamed from: e */
    public final String m101702e(List chaptersPath) {
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        return m101700d(chaptersPath).m108842b(((Number) CollectionsKt.m151093G0(chaptersPath)).intValue() + 1);
    }

    /* JADX INFO: renamed from: f */
    public final BookConfig m101703f() {
        BookConfig bookConfig = (BookConfig) new Gson().m87082m(this.config, BookConfig.class);
        return bookConfig == null ? new BookConfig(CollectionsKt.m151042n()) : bookConfig;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getConfig() {
        return this.config;
    }

    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getEncoding() {
        return this.encoding;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getFilename() {
        return this.filename;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m101707k() {
        return (m101674G() || m101675H()) && this.hash.length() > 0;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getHash() {
        return this.hash;
    }

    /* JADX INFO: renamed from: n */
    public final String m101709n(String interfaceLang) {
        String name;
        String name2;
        Intrinsics.m151744j(interfaceLang, "interfaceLang");
        if (this.langs.isEmpty()) {
            try {
                return StringsKt.m158044o1(this.name).toString();
            } catch (Exception unused) {
                return StringExtensionsKt.m108767f(StringsKt.m157963J(m101713r(), "_", " ", false, 4, null));
            }
        }
        for (LangEntity langEntity : this.langs) {
            if (Intrinsics.m151739e(langEntity.getLang(), interfaceLang) && (name2 = langEntity.getName()) != null && name2.length() > 0) {
                String name3 = langEntity.getName();
                Intrinsics.m151741g(name3);
                return name3;
            }
        }
        for (LangEntity langEntity2 : this.langs) {
            if (Intrinsics.m151739e(langEntity2.getLang(), "en") && (name = langEntity2.getName()) != null && name.length() > 0) {
                String name4 = langEntity2.getName();
                Intrinsics.m151741g(name4);
                return name4;
            }
        }
        if (this.name.length() > 0) {
            return this.name;
        }
        String name5 = ((LangEntity) CollectionsKt.m151146t0(this.langs)).getName();
        return name5 == null ? "Book without name" : name5;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Collection getLangs() {
        return this.langs;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: r */
    public final String m101713r() {
        return StringsKt.m158040m1(this.filename, ".", null, 2, null);
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Boolean getOffline() {
        return this.offline;
    }

    /* JADX INFO: renamed from: t */
    public final String m101715t() {
        String str = this.language;
        return (str == null || str.length() == 0) ? "en" : this.language;
    }

    /* JADX INFO: renamed from: u */
    public final int m101716u(List chaptersPath) {
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        return m101700d(chaptersPath).getParagraphsSize();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getSplitter() {
        return this.splitter;
    }

    /* JADX INFO: renamed from: w */
    public final String m101718w() {
        return this.config;
    }

    /* JADX INFO: renamed from: x */
    public final String m101719x() {
        String strE1;
        if (this.isWrapped) {
            String str = this.thumbnail;
            Intrinsics.m151741g(str);
            strE1 = (String) StringsKt.m157995O0(str, new String[]{"."}, false, 0, 6, null).get(0);
        } else {
            strE1 = this.thumbnail;
            if (strE1 == null || strE1.length() == 0) {
                strE1 = null;
            }
            if (strE1 == null) {
                String str2 = (String) StringsKt.m157995O0(this.filename, new String[]{"."}, false, 0, 6, null).get(0);
                strE1 = StringsKt.m158069E1(str2, Math.min(str2.length(), 100));
            }
        }
        return StringsKt.m157963J(strE1, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, "_", false, 4, null);
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* JADX INFO: renamed from: z */
    public final String m101721z() {
        return this.translation;
    }
}
