package com.yandex.div.json;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.parser.JsonTopologicalSorting;
import com.yandex.div.internal.parser.ParsingEnvironmentImpl;
import com.yandex.div.internal.parser.TemplateParsingErrorLogger;
import com.yandex.div.internal.util.CollectionsKt;
import com.yandex.div.json.JsonTemplate;
import com.yandex.div.json.templates.CachingTemplateProvider;
import com.yandex.div.json.templates.TemplateProvider;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003:\u0002#$B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010!¨\u0006%"}, m150671d2 = {"Lcom/yandex/div/json/TemplateParsingEnvironment;", "Lcom/yandex/div/json/JsonTemplate;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/json/ParsingEnvironment;", "Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "Lcom/yandex/div/json/templates/CachingTemplateProvider;", "mainTemplateProvider", "<init>", "(Lcom/yandex/div/json/ParsingErrorLogger;Lcom/yandex/div/json/templates/CachingTemplateProvider;)V", "Lorg/json/JSONObject;", "json", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lorg/json/JSONObject;)V", "", "", "e", "(Lorg/json/JSONObject;)Ljava/util/Map;", "Lcom/yandex/div/json/TemplateParsingEnvironment$TemplateParsingResult;", "f", "(Lorg/json/JSONObject;)Lcom/yandex/div/json/TemplateParsingEnvironment$TemplateParsingResult;", "a", "Lcom/yandex/div/json/ParsingErrorLogger;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/json/ParsingErrorLogger;", "Lcom/yandex/div/json/templates/CachingTemplateProvider;", "Lcom/yandex/div/json/templates/TemplateProvider;", "c", "Lcom/yandex/div/json/templates/TemplateProvider;", "()Lcom/yandex/div/json/templates/TemplateProvider;", "templates", "Lcom/yandex/div/json/TemplateParsingEnvironment$TemplateFactory;", "()Lcom/yandex/div/json/TemplateParsingEnvironment$TemplateFactory;", "templateFactory", "TemplateFactory", "TemplateParsingResult", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public abstract class TemplateParsingEnvironment<T extends JsonTemplate<?>> implements ParsingEnvironment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ParsingErrorLogger logger;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CachingTemplateProvider mainTemplateProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TemplateProvider templates;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J'\u0010\t\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/json/TemplateParsingEnvironment$TemplateFactory;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "", "topLevel", "Lorg/json/JSONObject;", "json", "a", "(Lcom/yandex/div/json/ParsingEnvironment;ZLorg/json/JSONObject;)Ljava/lang/Object;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public interface TemplateFactory<T> {
        /* JADX INFO: renamed from: a */
        Object mo124173a(ParsingEnvironment env, boolean topLevel, JSONObject json);
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\t\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B5\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00060\u0003¢\u0006\u0004\b\b\u0010\tR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR)\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00060\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/json/TemplateParsingEnvironment$TemplateParsingResult;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "", "parsedTemplates", "", "templateDependencies", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "a", "Ljava/util/Map;", "()Ljava/util/Map;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getTemplateDependencies", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class TemplateParsingResult<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Map parsedTemplates;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Map templateDependencies;

        public TemplateParsingResult(Map parsedTemplates, Map templateDependencies) {
            Intrinsics.m151744j(parsedTemplates, "parsedTemplates");
            Intrinsics.m151744j(templateDependencies, "templateDependencies");
            this.parsedTemplates = parsedTemplates;
            this.templateDependencies = templateDependencies;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Map getParsedTemplates() {
            return this.parsedTemplates;
        }
    }

    public TemplateParsingEnvironment(ParsingErrorLogger logger, CachingTemplateProvider mainTemplateProvider) {
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(mainTemplateProvider, "mainTemplateProvider");
        this.logger = logger;
        this.mainTemplateProvider = mainTemplateProvider;
        this.templates = mainTemplateProvider;
    }

    @Override // com.yandex.div.json.ParsingEnvironment
    /* JADX INFO: renamed from: a, reason: from getter */
    public TemplateProvider getTemplates() {
        return this.templates;
    }

    @Override // com.yandex.div.json.ParsingEnvironment
    /* JADX INFO: renamed from: b, reason: from getter */
    public ParsingErrorLogger getLogger() {
        return this.logger;
    }

    /* JADX INFO: renamed from: c */
    public abstract TemplateFactory getTemplateFactory();

    /* JADX INFO: renamed from: d */
    public final void m124170d(JSONObject json) {
        Intrinsics.m151744j(json, "json");
        this.mainTemplateProvider.m124206b(m124171e(json));
    }

    /* JADX INFO: renamed from: e */
    public final Map m124171e(JSONObject json) {
        Intrinsics.m151744j(json, "json");
        return m124172f(json).getParsedTemplates();
    }

    /* JADX INFO: renamed from: f */
    public final TemplateParsingResult m124172f(JSONObject json) {
        Intrinsics.m151744j(json, "json");
        Map mapM123527b = CollectionsKt.m123527b();
        Map mapM123527b2 = CollectionsKt.m123527b();
        try {
            Map mapM123462j = JsonTopologicalSorting.f135628a.m123462j(json, getLogger(), this);
            this.mainTemplateProvider.m124207c(mapM123527b);
            TemplateProvider templateProviderM124211b = TemplateProvider.INSTANCE.m124211b(mapM123527b);
            for (Map.Entry entry : mapM123462j.entrySet()) {
                String str = (String) entry.getKey();
                Set set = (Set) entry.getValue();
                try {
                    ParsingEnvironmentImpl parsingEnvironmentImpl = new ParsingEnvironmentImpl(templateProviderM124211b, new TemplateParsingErrorLogger(getLogger(), str));
                    TemplateFactory templateFactoryMo122792c = getTemplateFactory();
                    JSONObject jSONObject = json.getJSONObject(str);
                    Intrinsics.m151743i(jSONObject, "json.getJSONObject(name)");
                    mapM123527b.put(str, (JsonTemplate) templateFactoryMo122792c.mo124173a(parsingEnvironmentImpl, true, jSONObject));
                    if (!set.isEmpty()) {
                        mapM123527b2.put(str, set);
                    }
                } catch (ParsingException e3) {
                    getLogger().mo123478b(e3, str);
                }
            }
        } catch (Exception e4) {
            getLogger().mo123477a(e4);
        }
        return new TemplateParsingResult(mapM123527b, mapM123527b2);
    }
}
