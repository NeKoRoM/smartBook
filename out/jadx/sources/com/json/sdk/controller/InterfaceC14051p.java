package com.json.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.json.C13582i9;
import com.json.C14170v8;
import com.json.InterfaceC13498g;
import com.json.InterfaceC13535h;
import com.json.OpenUrl;
import com.json.OpenUrlConfigurations;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.p */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0007\b\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/sdk/controller/p;", "", "Landroid/content/Context;", "context", "Lcom/ironsource/ln;", "openUrl", "Lcom/ironsource/sdk/controller/p$c;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC14051p {

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.p$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014B\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0015J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/sdk/controller/p$a;", "Lcom/ironsource/sdk/controller/p;", "Landroid/content/Context;", "context", "Lcom/ironsource/ln;", "openUrl", "Lcom/ironsource/sdk/controller/p$c;", "a", "Lcom/ironsource/sdk/controller/p$b;", "Lcom/ironsource/sdk/controller/p$b;", "openUrlStrategy", "", "method", "Lcom/ironsource/mn;", "openUrlConfigurations", "Lcom/ironsource/h;", "activityIntentFactory", "Lcom/ironsource/g;", "actionIntentFactory", "<init>", "(Ljava/lang/String;Lcom/ironsource/mn;Lcom/ironsource/h;Lcom/ironsource/g;)V", "(Ljava/lang/String;Lcom/ironsource/mn;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC14051p {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private b openUrlStrategy;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String method, @NotNull OpenUrlConfigurations openUrlConfigurations) {
            this(method, openUrlConfigurations, new InterfaceC14046k.b(), new InterfaceC14046k.a());
            Intrinsics.m151744j(method, "method");
            Intrinsics.m151744j(openUrlConfigurations, "openUrlConfigurations");
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0057  */
        public a(@NotNull String method, @NotNull OpenUrlConfigurations openUrlConfigurations, @NotNull InterfaceC13535h activityIntentFactory, @NotNull InterfaceC13498g actionIntentFactory) {
            b aVar;
            Intrinsics.m151744j(method, "method");
            Intrinsics.m151744j(openUrlConfigurations, "openUrlConfigurations");
            Intrinsics.m151744j(activityIntentFactory, "activityIntentFactory");
            Intrinsics.m151744j(actionIntentFactory, "actionIntentFactory");
            int iHashCode = method.hashCode();
            if (iHashCode != -1455867212) {
                if (iHashCode != 109770977) {
                    if (iHashCode == 1224424441 && method.equals(C14170v8.h.f104145K)) {
                        aVar = new b.d(openUrlConfigurations, activityIntentFactory);
                    } else {
                        aVar = new b.C28356b(method);
                    }
                } else if (method.equals("store")) {
                    aVar = new b.c(openUrlConfigurations, activityIntentFactory);
                } else {
                    aVar = new b.C28356b(method);
                }
            } else if (method.equals(C14170v8.h.f104143J)) {
                aVar = new b.a(openUrlConfigurations, actionIntentFactory);
            } else {
                aVar = new b.C28356b(method);
            }
            this.openUrlStrategy = aVar;
        }

        @Override // com.json.sdk.controller.InterfaceC14051p
        @NotNull
        /* JADX INFO: renamed from: a */
        public c mo98012a(@NotNull Context context, @NotNull OpenUrl openUrl) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(openUrl, "openUrl");
            try {
                return this.openUrlStrategy.mo98013a(context, openUrl);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                String message = e3.getMessage();
                String message2 = (message == null || message.length() == 0) ? "" : e3.getMessage();
                Intrinsics.m151741g(message2);
                return new c.Error(message2);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.p$b */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/sdk/controller/p$b;", "", "Landroid/content/Context;", "context", "Lcom/ironsource/ln;", "openUrl", "Lcom/ironsource/sdk/controller/p$c;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface b {

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.p$b$a */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/sdk/controller/p$b$a;", "Lcom/ironsource/sdk/controller/p$b;", "Landroid/content/Context;", "context", "Lcom/ironsource/ln;", "openUrl", "Lcom/ironsource/sdk/controller/p$c;", "a", "Lcom/ironsource/mn;", "Lcom/ironsource/mn;", "configurations", "Lcom/ironsource/g;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/g;", "intentFactory", "<init>", "(Lcom/ironsource/mn;Lcom/ironsource/g;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        @SourceDebugExtension
        public static final class a implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            private final OpenUrlConfigurations configurations;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            private final InterfaceC13498g intentFactory;

            public a(@NotNull OpenUrlConfigurations configurations, @NotNull InterfaceC13498g intentFactory) {
                Intrinsics.m151744j(configurations, "configurations");
                Intrinsics.m151744j(intentFactory, "intentFactory");
                this.configurations = configurations;
                this.intentFactory = intentFactory;
            }

            @Override // com.json.sdk.controller.InterfaceC14051p.b
            @NotNull
            /* JADX INFO: renamed from: a */
            public c mo98013a(@NotNull Context context, @NotNull OpenUrl openUrl) {
                Intrinsics.m151744j(context, "context");
                Intrinsics.m151744j(openUrl, "openUrl");
                if (TextUtils.isEmpty(openUrl.m95957d())) {
                    return new c.Error("url is empty");
                }
                Intent intentMo94761a = this.intentFactory.mo94761a();
                intentMo94761a.setData(Uri.parse(openUrl.m95957d()));
                String strM95956c = openUrl.m95956c();
                if (strM95956c != null && strM95956c.length() != 0) {
                    intentMo94761a = intentMo94761a.setPackage(openUrl.m95956c());
                    Intrinsics.m151743i(intentMo94761a, "this.setPackage(openUrl.packageName)");
                }
                if (!(context instanceof Activity)) {
                    intentMo94761a = intentMo94761a.addFlags(this.configurations.m97020c());
                }
                Intrinsics.m151743i(intentMo94761a, "intentFactory\n          …ations.flags) else this }");
                context.startActivity(intentMo94761a);
                return c.b.f103273a;
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.p$b$b, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\r"}, m150671d2 = {"Lcom/ironsource/sdk/controller/p$b$b;", "Lcom/ironsource/sdk/controller/p$b;", "Landroid/content/Context;", "context", "Lcom/ironsource/ln;", "openUrl", "Lcom/ironsource/sdk/controller/p$c;", "a", "", "Ljava/lang/String;", "method", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class C28356b implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            private final String method;

            public C28356b(@NotNull String method) {
                Intrinsics.m151744j(method, "method");
                this.method = method;
            }

            @Override // com.json.sdk.controller.InterfaceC14051p.b
            @NotNull
            /* JADX INFO: renamed from: a */
            public c mo98013a(@NotNull Context context, @NotNull OpenUrl openUrl) {
                Intrinsics.m151744j(context, "context");
                Intrinsics.m151744j(openUrl, "openUrl");
                return new c.Error("method " + this.method + " is unsupported");
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.p$b$c */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/sdk/controller/p$b$c;", "Lcom/ironsource/sdk/controller/p$b;", "Landroid/content/Context;", "context", "Lcom/ironsource/ln;", "openUrl", "Lcom/ironsource/sdk/controller/p$c;", "a", "Lcom/ironsource/mn;", "Lcom/ironsource/mn;", "configurations", "Lcom/ironsource/h;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/h;", "intentFactory", "<init>", "(Lcom/ironsource/mn;Lcom/ironsource/h;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class c implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            private final OpenUrlConfigurations configurations;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            private final InterfaceC13535h intentFactory;

            public c(@NotNull OpenUrlConfigurations configurations, @NotNull InterfaceC13535h intentFactory) {
                Intrinsics.m151744j(configurations, "configurations");
                Intrinsics.m151744j(intentFactory, "intentFactory");
                this.configurations = configurations;
                this.intentFactory = intentFactory;
            }

            @Override // com.json.sdk.controller.InterfaceC14051p.b
            @NotNull
            /* JADX INFO: renamed from: a */
            public c mo98013a(@NotNull Context context, @NotNull OpenUrl openUrl) {
                Intrinsics.m151744j(context, "context");
                Intrinsics.m151744j(openUrl, "openUrl");
                context.startActivity(new OpenUrlActivity.C14029e(this.intentFactory).m97879a(this.configurations.m97020c()).m97880a(openUrl.m95957d()).m97882b(true).m97883c(true).m97878a(context));
                return c.b.f103273a;
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.p$b$d */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/sdk/controller/p$b$d;", "Lcom/ironsource/sdk/controller/p$b;", "Landroid/content/Context;", "context", "Lcom/ironsource/ln;", "openUrl", "Lcom/ironsource/sdk/controller/p$c;", "a", "Lcom/ironsource/mn;", "Lcom/ironsource/mn;", "configurations", "Lcom/ironsource/h;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/h;", "intentFactory", "<init>", "(Lcom/ironsource/mn;Lcom/ironsource/h;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class d implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            private final OpenUrlConfigurations configurations;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            private final InterfaceC13535h intentFactory;

            public d(@NotNull OpenUrlConfigurations configurations, @NotNull InterfaceC13535h intentFactory) {
                Intrinsics.m151744j(configurations, "configurations");
                Intrinsics.m151744j(intentFactory, "intentFactory");
                this.configurations = configurations;
                this.intentFactory = intentFactory;
            }

            @Override // com.json.sdk.controller.InterfaceC14051p.b
            @NotNull
            /* JADX INFO: renamed from: a */
            public c mo98013a(@NotNull Context context, @NotNull OpenUrl openUrl) {
                Intrinsics.m151744j(context, "context");
                Intrinsics.m151744j(openUrl, "openUrl");
                context.startActivity(new OpenUrlActivity.C14029e(this.intentFactory).m97879a(this.configurations.m97020c()).m97880a(openUrl.m95957d()).m97881a(this.configurations.m97021d()).m97882b(true).m97878a(context));
                return c.b.f103273a;
            }
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        c mo98013a(@NotNull Context context, @NotNull OpenUrl openUrl);
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.p$c */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/sdk/controller/p$c;", "", "<init>", "()V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/sdk/controller/p$c$a;", "Lcom/ironsource/sdk/controller/p$c$b;", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static abstract class c {

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.p$c$a, reason: from toString */
        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0005\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/sdk/controller/p$c$a;", "Lcom/ironsource/sdk/controller/p$c;", "", "a", "errorMessage", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final /* data */ class Error extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            private final String errorMessage;

            /* JADX WARN: Multi-variable type inference failed */
            public Error() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull String errorMessage) {
                super(null);
                Intrinsics.m151744j(errorMessage, "errorMessage");
                this.errorMessage = errorMessage;
            }

            public /* synthetic */ Error(String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this((i3 & 1) != 0 ? "" : str);
            }

            /* JADX INFO: renamed from: a */
            public static /* synthetic */ Error m98014a(Error error, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = error.errorMessage;
                }
                return error.m98015a(str);
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final Error m98015a(@NotNull String errorMessage) {
                Intrinsics.m151744j(errorMessage, "errorMessage");
                return new Error(errorMessage);
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @NotNull
            /* JADX INFO: renamed from: b */
            public final String m98017b() {
                return this.errorMessage;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.m151739e(this.errorMessage, ((Error) other).errorMessage);
            }

            public int hashCode() {
                return this.errorMessage.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(errorMessage=" + this.errorMessage + ')';
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.p$c$b */
        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/ironsource/sdk/controller/p$c$b;", "Lcom/ironsource/sdk/controller/p$c;", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class b extends c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f103273a = new b();

            private b() {
                super(null);
            }
        }

        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    c mo98012a(@NotNull Context context, @NotNull OpenUrl openUrl);
}
