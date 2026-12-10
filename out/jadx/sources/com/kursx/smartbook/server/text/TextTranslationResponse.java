package com.kursx.smartbook.server.text;

import com.google.gson.annotations.SerializedName;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.shared.dto.TranslationDto;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.dto.TranslationVariantDto;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.p420ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\rj\b\u0012\u0004\u0012\u00020\u0004`\u000f0\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u001dR*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00040\rj\b\u0012\u0004\u0012\u00020\u0004`\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Lcom/kursx/smartbook/server/text/TextTranslationResponse;", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "<init>", "()V", "", "text", "(Ljava/lang/String;)V", "Lcom/kursx/smartbook/entities/TextTranslator;", "translator", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/TextTranslator;)V", "Lcom/kursx/smartbook/entities/Translator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/entities/Translator;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", "Lkotlin/collections/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/util/ArrayList;", "", "c", "()Ljava/util/Set;", "", "a", "()Ljava/util/List;", "e", "()Ljava/lang/String;", "Lcom/kursx/smartbook/entities/Translator;", "getTranslator", "f", "(Lcom/kursx/smartbook/entities/Translator;)V", "Ljava/util/ArrayList;", "getText", "()Ljava/util/ArrayList;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TextTranslationResponse implements TranslationResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private transient Translator translator;

    @SerializedName("text")
    @NotNull
    private final ArrayList<String> text;

    public TextTranslationResponse() {
        this.translator = TextTranslator.Text;
        this.text = new ArrayList<>();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextTranslationResponse(String text) {
        this();
        Intrinsics.m151744j(text, "text");
        this.text.add(text);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextTranslationResponse(String text, TextTranslator translator) {
        this();
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(translator, "translator");
        this.text.add(text);
        this.translator = translator;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: a */
    public List mo106150a() {
        return CollectionsKt.m151033e(this.text);
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: b, reason: from getter */
    public Translator getTranslator() {
        return this.translator;
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: c */
    public Set mo106152c() {
        return SetsKt.m151242e();
    }

    @Override // com.kursx.smartbook.shared.dto.TranslationResponse
    /* JADX INFO: renamed from: d */
    public ArrayList mo106153d(String text) {
        Intrinsics.m151744j(text, "text");
        return CollectionsKt.m151036h(new TranslationVariantDto(text, CollectionsKt.m151036h(new TranslationDto(m106519e(), null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null)), null, null, null, null, 60, null));
    }

    /* JADX INFO: renamed from: e */
    public final String m106519e() {
        String str = (String) CollectionsKt.m151152w0(this.text);
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: f */
    public final void m106520f(Translator translator) {
        Intrinsics.m151744j(translator, "<set-?>");
        this.translator = translator;
    }
}
