package com.json;

import android.graphics.drawable.Drawable;
import android.webkit.URLUtil;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.rg */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\b\u0010\tJ&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\n\u0010\tJ&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/rg;", "Lcom/ironsource/sg;", "", "url", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Result;", "Landroid/graphics/drawable/Drawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/Object;", "c", "a", "Lcom/ironsource/o8;", "Lcom/ironsource/o8;", "connectionFactory", "<init>", "(Lcom/ironsource/o8;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13985rg implements InterfaceC14067sg {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13866o8 connectionFactory;

    /* JADX WARN: Multi-variable type inference failed */
    public C13985rg() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C13985rg(@NotNull InterfaceC13866o8 connectionFactory) {
        Intrinsics.m151744j(connectionFactory, "connectionFactory");
        this.connectionFactory = connectionFactory;
    }

    public /* synthetic */ C13985rg(InterfaceC13866o8 interfaceC13866o8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? C14171v9.f104285a : interfaceC13866o8);
    }

    /* JADX INFO: renamed from: b */
    private final Object m97736b(String url) {
        Exception exc;
        File file = new File(url);
        if (file.exists()) {
            Drawable drawableCreateFromPath = Drawable.createFromPath(file.getPath());
            if (drawableCreateFromPath != null) {
                return Result.m150685b(drawableCreateFromPath);
            }
            Result.Companion companion = Result.INSTANCE;
            exc = new Exception("failed to create a drawable");
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            exc = new Exception("file does not exists");
        }
        return Result.m150685b(ResultKt.m150694a(exc));
    }

    /* JADX INFO: renamed from: c */
    private final Object m97737c(String url) {
        InputStream inputStreamMo97205a = this.connectionFactory.mo97205a(url);
        try {
            Object objCreateFromStream = Drawable.createFromStream(inputStreamMo97205a, new File(url).getName());
            CloseableKt.m151481a(inputStreamMo97205a, null);
            if (objCreateFromStream == null) {
                Result.Companion companion = Result.INSTANCE;
                objCreateFromStream = ResultKt.m150694a(new Exception("failed to create a drawable"));
            }
            return Result.m150685b(objCreateFromStream);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(inputStreamMo97205a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final boolean m97738d(String url) {
        return URLUtil.isHttpsUrl(url);
    }

    @Override // com.json.InterfaceC14067sg
    @NotNull
    /* JADX INFO: renamed from: a */
    public Object mo97739a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        try {
            return m97738d(url) ? m97737c(url) : m97736b(url);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            Result.Companion companion = Result.INSTANCE;
            return Result.m150685b(ResultKt.m150694a(e3));
        }
    }
}
