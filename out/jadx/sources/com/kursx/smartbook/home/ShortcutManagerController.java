package com.kursx.smartbook.home;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Icon;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.translation.translator.ExternalTranslatorActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0083@¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/home/ShortcutManagerController;", "", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/common/files/FilesManager;)V", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Landroid/graphics/drawable/Icon;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/table/BookEntity;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "books", "", "c", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/pm/ShortcutInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;)Landroid/content/pm/ShortcutInfo;", "a", "Landroid/content/Context;", "Lcom/kursx/smartbook/common/files/FilesManager;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ShortcutManagerController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FilesManager filesManager;

    public ShortcutManagerController(Context context, FilesManager filesManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(filesManager, "filesManager");
        this.context = context;
        this.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: b */
    private final Object m103077b(FilesManager filesManager, BookEntity bookEntity, Context context, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new ShortcutManagerController$createBitmap$2(filesManager, bookEntity, context, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:42:0x0137  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x010d -> B:36:0x010f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public final java.lang.Object m103078c(java.util.List r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.home.ShortcutManagerController.m103078c(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: d */
    public final ShortcutInfo m103079d(Context context) {
        Intrinsics.m151744j(context, "context");
        Intent intent = new Intent(context, (Class<?>) ExternalTranslatorActivity.class);
        intent.setAction("android.intent.action.VIEW");
        ShortcutInfo shortcutInfoBuild = AbstractC14814u.m103364a(context, "translator").setShortLabel(context.getString(com.kursx.smartbook.shared.R.string.f117476B7)).setIntent(intent).setIcon(Icon.createWithResource(context, com.kursx.smartbook.res.R.drawable.f114259s)).build();
        Intrinsics.m151743i(shortcutInfoBuild, "build(...)");
        return shortcutInfoBuild;
    }
}
