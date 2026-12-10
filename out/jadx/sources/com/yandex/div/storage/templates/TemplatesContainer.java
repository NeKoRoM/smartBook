package com.yandex.div.storage.templates;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.yandex.div.data.DivParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.templates.CachingTemplateProvider;
import com.yandex.div.storage.DivStorage;
import com.yandex.div.storage.DivStorageErrorException;
import com.yandex.div.storage.analytics.ErrorExplanation;
import com.yandex.div.storage.histogram.HistogramNameProvider;
import com.yandex.div.storage.histogram.HistogramRecorder;
import com.yandex.div2.DivTemplate;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u0011*\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0012¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0016\u0010$\u001a\u0004\u0018\u00010\u00118\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010.\u001a\u0012\u0012\b\u0012\u00060\u0011j\u0002`*\u0012\u0004\u0012\u00020+0)8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b,\u0010-R$\u00101\u001a\u0012\u0012\b\u0012\u00060\u0011j\u0002`*\u0012\u0004\u0012\u00020/0)8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b0\u0010-R\u001d\u00107\u001a\u0004\u0018\u0001028RX\u0092\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u00068"}, m150671d2 = {"Lcom/yandex/div/storage/templates/TemplatesContainer;", "", "Lcom/yandex/div/storage/DivStorage;", "divStorage", "Lcom/yandex/div/json/ParsingErrorLogger;", "errorLogger", "Lcom/yandex/div/storage/histogram/HistogramRecorder;", "histogramRecorder", "Ljavax/inject/Provider;", "Lcom/yandex/div/storage/templates/DivParsingHistogramProxy;", "parsingHistogramProxy", "Lcom/yandex/div/storage/histogram/HistogramNameProvider;", "histogramNameProvider", "<init>", "(Lcom/yandex/div/storage/DivStorage;Lcom/yandex/div/json/ParsingErrorLogger;Lcom/yandex/div/storage/histogram/HistogramRecorder;Ljavax/inject/Provider;Lcom/yandex/div/storage/histogram/HistogramNameProvider;)V", "Lcom/yandex/div/json/templates/CachingTemplateProvider;", "Lcom/yandex/div2/DivTemplate;", "", "e", "(Lcom/yandex/div/json/templates/CachingTemplateProvider;)Ljava/lang/String;", "cardId", "groupId", "templateId", "Lcom/yandex/div/storage/analytics/ErrorExplanation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/yandex/div/storage/analytics/ErrorExplanation;", "a", "Lcom/yandex/div/storage/DivStorage;", "Lcom/yandex/div/json/ParsingErrorLogger;", "c", "Lcom/yandex/div/storage/histogram/HistogramRecorder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljavax/inject/Provider;", "Lcom/yandex/div/storage/histogram/HistogramNameProvider;", "f", "Ljava/lang/String;", "histogramComponentName", "Lcom/yandex/div/storage/templates/CommonTemplatesPool;", "g", "Lcom/yandex/div/storage/templates/CommonTemplatesPool;", "templatesPool", "", "Lcom/yandex/div/storage/templates/GroupId;", "Lcom/yandex/div/storage/templates/TemplateReferenceResolver;", "h", "Ljava/util/Map;", "groupTemplateReferences", "Lcom/yandex/div/data/DivParsingEnvironment;", "i", "templateEnvironments", "Ljava/security/MessageDigest;", "j", "Lkotlin/Lazy;", "getMessageDigest", "()Ljava/security/MessageDigest;", "messageDigest", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class TemplatesContainer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivStorage divStorage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ParsingErrorLogger errorLogger;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final HistogramRecorder histogramRecorder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Provider parsingHistogramProxy;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final HistogramNameProvider histogramNameProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String histogramComponentName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final CommonTemplatesPool templatesPool;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Map groupTemplateReferences;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Map templateEnvironments;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Lazy messageDigest;

    public TemplatesContainer(DivStorage divStorage, ParsingErrorLogger errorLogger, HistogramRecorder histogramRecorder, Provider parsingHistogramProxy, HistogramNameProvider histogramNameProvider) {
        Intrinsics.m151744j(divStorage, "divStorage");
        Intrinsics.m151744j(errorLogger, "errorLogger");
        Intrinsics.m151744j(histogramRecorder, "histogramRecorder");
        Intrinsics.m151744j(parsingHistogramProxy, "parsingHistogramProxy");
        this.divStorage = divStorage;
        this.errorLogger = errorLogger;
        this.histogramRecorder = histogramRecorder;
        this.parsingHistogramProxy = parsingHistogramProxy;
        this.histogramNameProvider = histogramNameProvider;
        String strM124412a = histogramNameProvider != null ? histogramNameProvider.m124412a() : null;
        this.histogramComponentName = strM124412a;
        this.templatesPool = new CommonTemplatesPool(divStorage, errorLogger, strM124412a, histogramRecorder, parsingHistogramProxy);
        this.groupTemplateReferences = new LinkedHashMap();
        this.templateEnvironments = new LinkedHashMap();
        this.messageDigest = LazyKt.m150666b(new Function0<MessageDigest>() { // from class: com.yandex.div.storage.templates.TemplatesContainer$messageDigest$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final MessageDigest invoke() {
                try {
                    return MessageDigest.getInstance(SameMD5.TAG);
                } catch (NoSuchAlgorithmException e3) {
                    this.f136648g.errorLogger.mo123477a(new IllegalStateException("Storage cannot work with templates!", e3));
                    return null;
                }
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m124435c(String str, TemplatesContainer templatesContainer, String str2, List list) {
        if (str == null) {
            return false;
        }
        try {
            return templatesContainer.divStorage.mo124260c(str, str2);
        } catch (DivStorageErrorException e3) {
            list.add(e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m124436d(String str, TemplatesContainer templatesContainer, List list) {
        if (str == null) {
            return false;
        }
        try {
            return templatesContainer.divStorage.mo124259b(str);
        } catch (DivStorageErrorException e3) {
            list.add(e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private String m124437e(CachingTemplateProvider cachingTemplateProvider) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        cachingTemplateProvider.m124207c(linkedHashMap);
        return "in-memory templates count: " + linkedHashMap.size();
    }

    /* JADX INFO: renamed from: b */
    public ErrorExplanation m124438b(String cardId, String groupId, String templateId) {
        String str;
        String strM124437e;
        Intrinsics.m151744j(groupId, "groupId");
        Intrinsics.m151744j(templateId, "templateId");
        TemplateReferenceResolver templateReferenceResolver = (TemplateReferenceResolver) this.groupTemplateReferences.get(groupId);
        String strM124432b = templateReferenceResolver != null ? templateReferenceResolver.m124432b(templateId) : null;
        DivParsingEnvironment divParsingEnvironment = (DivParsingEnvironment) this.templateEnvironments.get(groupId);
        CachingTemplateProvider cachingTemplateProviderM122793h = divParsingEnvironment != null ? divParsingEnvironment.getTemplates() : null;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        if ((cachingTemplateProviderM122793h != null ? (DivTemplate) cachingTemplateProviderM122793h.get(templateId) : null) != null) {
            str = "unknown, template is loaded";
        } else if (!m124436d(strM124432b, this, arrayList)) {
            sb.append("supported responses: " + CollectionsKt.m151091E0(this.groupTemplateReferences.keySet(), null, null, null, 0, null, null, 63, null));
            if (this.groupTemplateReferences.keySet().contains(groupId)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(' ');
                sb2.append(cachingTemplateProviderM122793h != null ? m124437e(cachingTemplateProviderM122793h) : null);
                sb.append(sb2.toString());
                str = "cached, but loaded partially";
            } else {
                str = "cached, but not loaded into memory";
            }
        } else if (m124435c(cardId, this, groupId, arrayList)) {
            if (arrayList.isEmpty()) {
                str = "not present in original response";
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    sb.append(((DivStorageErrorException) it.next()).getMessage() + ";\n");
                }
                str = "fatal exception when explaining reason";
            }
            if (cachingTemplateProviderM122793h != null && (strM124437e = m124437e(cachingTemplateProviderM122793h)) != null) {
                sb.append(strM124437e);
            }
        } else {
            str = "access templates ahead of time";
        }
        return new ErrorExplanation(str, sb.toString());
    }
}
