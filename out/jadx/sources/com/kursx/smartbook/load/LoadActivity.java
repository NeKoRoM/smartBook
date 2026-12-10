package com.kursx.smartbook.load;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.os.BundleKt;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContracts;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14330zk;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.files.ContentManager;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FileExtensionsKt;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.load.epub.EpubLoader;
import com.kursx.smartbook.load.fb2.FB2Loader;
import com.kursx.smartbook.load.p217sb.SBLoader;
import com.kursx.smartbook.load.p217sb.SBZipLoader;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BooksRepository;
import com.kursx.smartbook.parallator.ParallatorActivity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PdfDialog;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.files.Files;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 Ð\u00012\u00020\u0001:\u0002Ñ\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n0\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010Q\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010a\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010i\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010q\u001a\u00020j8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010y\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010\u0081\u0001\u001a\u00020z8\u0006@\u0006X\u0087.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R*\u0010\u0089\u0001\u001a\u00030\u0082\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R*\u0010\u0091\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R&\u0010\u0095\u0001\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010\\\u001a\u0005\b\u0093\u0001\u0010^\"\u0005\b\u0094\u0001\u0010`R*\u0010\u009d\u0001\u001a\u00030\u0096\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R*\u0010¥\u0001\u001a\u00030\u009e\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R*\u0010\u00ad\u0001\u001a\u00030¦\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R*\u0010µ\u0001\u001a\u00030®\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R*\u0010½\u0001\u001a\u00030¶\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R\u001a\u0010Á\u0001\u001a\u00030¾\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001a\u0010Å\u0001\u001a\u00030Â\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001a\u0010É\u0001\u001a\u00030Æ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R)\u0010Ï\u0001\u001a\u0014\u0012\u000f\u0012\r Ì\u0001*\u0005\u0018\u00010Ë\u00010Ë\u00010Ê\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001¨\u0006Ò\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/load/LoadActivity;", "Lcom/kursx/smartbook/shared/BottomActivity;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "e1", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data", "", "Y0", "(Landroid/net/Uri;)V", "Ljava/io/File;", "input", "b1", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "downloadHandler", "Z0", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/shared/PdfDialog;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/PdfDialog;", "Q0", "()Lcom/kursx/smartbook/shared/PdfDialog;", "setPdfDialog", "(Lcom/kursx/smartbook/shared/PdfDialog;)V", "pdfDialog", "Lcom/kursx/smartbook/db/DatabaseHelper;", "l", "Lcom/kursx/smartbook/db/DatabaseHelper;", "J0", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDbHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "dbHelper", "Lcom/kursx/smartbook/shared/NetworkManager;", "m", "Lcom/kursx/smartbook/shared/NetworkManager;", "P0", "()Lcom/kursx/smartbook/shared/NetworkManager;", "setNetworkManager", "(Lcom/kursx/smartbook/shared/NetworkManager;)V", "networkManager", "Lcom/kursx/smartbook/common/files/FilesManager;", C13832nb.f102296q, "Lcom/kursx/smartbook/common/files/FilesManager;", "O0", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/db/repository/BooksRepository;", "o", "Lcom/kursx/smartbook/db/repository/BooksRepository;", "getBooksRepository", "()Lcom/kursx/smartbook/db/repository/BooksRepository;", "setBooksRepository", "(Lcom/kursx/smartbook/db/repository/BooksRepository;)V", "booksRepository", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "S0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/server/Server;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/server/Server;", "W0", "()Lcom/kursx/smartbook/server/Server;", "setServer", "(Lcom/kursx/smartbook/server/Server;)V", C14330zk.f104882a, "Lcom/kursx/smartbook/db/dao/BooksDao;", "r", "Lcom/kursx/smartbook/db/dao/BooksDao;", "getBooksDao", "()Lcom/kursx/smartbook/db/dao/BooksDao;", "setBooksDao", "(Lcom/kursx/smartbook/db/dao/BooksDao;)V", "booksDao", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "s", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "pChecker", "Lcom/kursx/smartbook/common/PreferredLanguage;", "t", "Lcom/kursx/smartbook/common/PreferredLanguage;", "R0", "()Lcom/kursx/smartbook/common/PreferredLanguage;", "setPreferredLanguage", "(Lcom/kursx/smartbook/common/PreferredLanguage;)V", "preferredLanguage", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "u", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "K0", "()Lcom/kursx/smartbook/common/files/DirectoriesManager;", "setDirectoriesManager", "(Lcom/kursx/smartbook/common/files/DirectoriesManager;)V", "directoriesManager", "Lcom/kursx/smartbook/shared/FileSystemStateManager;", "v", "Lcom/kursx/smartbook/shared/FileSystemStateManager;", "N0", "()Lcom/kursx/smartbook/shared/FileSystemStateManager;", "setFileSystemStateManager", "(Lcom/kursx/smartbook/shared/FileSystemStateManager;)V", "fileSystemStateManager", "Lcom/kursx/smartbook/shared/routing/Router;", "w", "Lcom/kursx/smartbook/shared/routing/Router;", "T0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/StringResource;", "x", "Lcom/kursx/smartbook/shared/StringResource;", "X0", "()Lcom/kursx/smartbook/shared/StringResource;", "setStringResource", "(Lcom/kursx/smartbook/shared/StringResource;)V", "stringResource", "Lcom/kursx/smartbook/prefs/Preferences;", "y", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "z", "getPurchasesChecker", "setPurchasesChecker", "purchasesChecker", "Lcom/kursx/smartbook/server/Backends;", "A", "Lcom/kursx/smartbook/server/Backends;", "getBackends", "()Lcom/kursx/smartbook/server/Backends;", "setBackends", "(Lcom/kursx/smartbook/server/Backends;)V", "backends", "Lcom/kursx/smartbook/load/fb2/FB2Loader;", "B", "Lcom/kursx/smartbook/load/fb2/FB2Loader;", "M0", "()Lcom/kursx/smartbook/load/fb2/FB2Loader;", "setFB2Loader", "(Lcom/kursx/smartbook/load/fb2/FB2Loader;)V", "fB2Loader", "Lcom/kursx/smartbook/load/epub/EpubLoader;", "C", "Lcom/kursx/smartbook/load/epub/EpubLoader;", "L0", "()Lcom/kursx/smartbook/load/epub/EpubLoader;", "setEpubLoader", "(Lcom/kursx/smartbook/load/epub/EpubLoader;)V", "epubLoader", "Lcom/kursx/smartbook/load/sb/SBLoader;", "D", "Lcom/kursx/smartbook/load/sb/SBLoader;", "U0", "()Lcom/kursx/smartbook/load/sb/SBLoader;", "setSbLoader", "(Lcom/kursx/smartbook/load/sb/SBLoader;)V", "sbLoader", "Lcom/kursx/smartbook/load/sb/SBZipLoader;", "E", "Lcom/kursx/smartbook/load/sb/SBZipLoader;", "V0", "()Lcom/kursx/smartbook/load/sb/SBZipLoader;", "setSbZipLoader", "(Lcom/kursx/smartbook/load/sb/SBZipLoader;)V", "sbZipLoader", "Landroid/widget/ProgressBar;", "F", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/TextView;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Landroid/widget/TextView;", "textView", "Landroid/widget/LinearLayout;", "H", "Landroid/widget/LinearLayout;", "relativeLayout", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "I", "Landroidx/activity/result/ActivityResultLauncher;", "permissionLauncher", "J", "Companion", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class LoadActivity extends Hilt_LoadActivity {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: K */
    private static int f111025K = 2643;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public Backends backends;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public FB2Loader fB2Loader;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public EpubLoader epubLoader;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public SBLoader sbLoader;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public SBZipLoader sbZipLoader;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private ProgressBar progressBar;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private TextView textView;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private LinearLayout relativeLayout;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final ActivityResultLauncher permissionLauncher;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public PdfDialog pdfDialog;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public DatabaseHelper dbHelper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public NetworkManager networkManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public BooksRepository booksRepository;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Server server;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public BooksDao booksDao;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public PurchasesChecker pChecker;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public PreferredLanguage preferredLanguage;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public FileSystemStateManager fileSystemStateManager;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public StringResource stringResource;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/load/LoadActivity$Companion;", "", "<init>", "()V", "", "FINISH_CODE", "I", "a", "()I", "setFINISH_CODE", "(I)V", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m103991a() {
            return LoadActivity.f111025K;
        }
    }

    public LoadActivity() {
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.kursx.smartbook.load.e
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                LoadActivity.m103972d1(this.f111099b, (Boolean) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.permissionLauncher = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: renamed from: Y0 */
    private final void m103967Y0(Uri data) {
        ProgressBar progressBar = null;
        if (data != null) {
            String string = data.toString();
            Intrinsics.m151743i(string, "toString(...)");
            if (StringsKt.m157971R(string, "http", false, 2, null) || Util.f118038a.m108587b(this, this.permissionLauncher)) {
                BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new LoadActivity$handleIntent$1(this, data, null), 3, null);
                return;
            }
            return;
        }
        TextView textView = this.textView;
        if (textView == null) {
            Intrinsics.m151734B("textView");
            textView = null;
        }
        textView.setText(getString(com.kursx.smartbook.shared.R.string.f117563L4));
        ProgressBar progressBar2 = this.progressBar;
        if (progressBar2 == null) {
            Intrinsics.m151734B("progressBar");
        } else {
            progressBar = progressBar2;
        }
        ViewExtensionsKt.m108795p(progressBar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public final Object m103968Z0(Uri uri, Function1 function1, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new LoadActivity$loadFile$2(uri, this, function1, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static final void m103969a1(LoadActivity loadActivity, View view) {
        Uri data = loadActivity.getIntent().getData();
        if (data != null) {
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(loadActivity), null, null, new LoadActivity$onCreate$2$1$1(loadActivity, data, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: b1 */
    public final Object m103970b1(File file, Continuation continuation) {
        LoadActivity$openFile$1 loadActivity$openFile$1;
        BookLoader bookLoaderM103988V0;
        LoadActivity loadActivity;
        if (continuation instanceof LoadActivity$openFile$1) {
            loadActivity$openFile$1 = (LoadActivity$openFile$1) continuation;
            int i3 = loadActivity$openFile$1.f111067o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loadActivity$openFile$1.f111067o = i3 - Integer.MIN_VALUE;
            } else {
                loadActivity$openFile$1 = new LoadActivity$openFile$1(this, continuation);
            }
        } else {
            loadActivity$openFile$1 = new LoadActivity$openFile$1(this, continuation);
        }
        Object objM108285d = loadActivity$openFile$1.f111065m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = loadActivity$openFile$1.f111067o;
        TextView textView = null;
        LinearLayout linearLayout = null;
        if (i4 != 0) {
            if (i4 == 1) {
                loadActivity = (LoadActivity) loadActivity$openFile$1.f111064l;
                ResultKt.m150695b(objM108285d);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM108285d);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(objM108285d);
        String name = file.getName();
        Intrinsics.m151743i(name, "getName(...)");
        String strM108765d = StringExtensionsKt.m108765d(name);
        if (StringExtensionsKt.m108763b(strM108765d, FileExtension.PDF)) {
            PdfDialog pdfDialogM103983Q0 = m103983Q0();
            String string = getString(com.kursx.smartbook.shared.R.string.f117514G0);
            Intrinsics.m151743i(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{file.getName()}, 1));
            Intrinsics.m151743i(str, "format(...)");
            pdfDialogM103983Q0.m108380g(this, str, com.kursx.smartbook.shared.R.string.f117675Y, new Function0() { // from class: com.kursx.smartbook.load.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LoadActivity.m103971c1(this.f111184b);
                }
            });
            return Unit.f175455a;
        }
        if (!StringExtensionsKt.m108763b(strM108765d, FileExtension.ZIP)) {
            if (StringExtensionsKt.m108763b(strM108765d, FileExtension.TXT)) {
                Router routerM103986T0 = m103986T0();
                Intent data = new Intent(getBaseContext(), (Class<?>) ParallatorActivity.class).setData(Uri.fromFile(file));
                Intrinsics.m151743i(data, "setData(...)");
                routerM103986T0.mo104100e(data, true);
                return Unit.f175455a;
            }
            if (StringExtensionsKt.m108763b(strM108765d, FileExtension.TTF)) {
                Files.f118226a.m108810c(file, new File(m103981O0().getDirectoriesManager().getFontsDir(), file.getName()));
                Router.DefaultImpls.m108934c(m103986T0(), DestinationActivity.InterfaceSettings.f117280b, BundleKt.m27422b(TuplesKt.m150704a("FONT", "FONT")), true, false, null, 24, null);
                return Unit.f175455a;
            }
            if (StringExtensionsKt.m108763b(strM108765d, FileExtension.FB2)) {
                bookLoaderM103988V0 = m103979M0();
            } else if (StringExtensionsKt.m108763b(strM108765d, FileExtension.EPUB)) {
                bookLoaderM103988V0 = m103978L0();
            } else if (StringExtensionsKt.m108763b(strM108765d, FileExtension.SB)) {
                bookLoaderM103988V0 = m103987U0();
            } else {
                if (!StringExtensionsKt.m108763b(strM108765d, FileExtension.SB2)) {
                    TextView textView2 = this.textView;
                    if (textView2 == null) {
                        Intrinsics.m151734B("textView");
                    } else {
                        textView = textView2;
                    }
                    String string2 = getString(com.kursx.smartbook.shared.R.string.f117514G0);
                    Intrinsics.m151743i(string2, "getString(...)");
                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{file.getName()}, 1));
                    Intrinsics.m151743i(str2, "format(...)");
                    textView.setText(str2);
                    ViewExtensionsKt.m108797r(ActivityExtensionsKt.m108698e(this, R.id.f111075a));
                    return Unit.f175455a;
                }
                bookLoaderM103988V0 = m103988V0();
            }
            TextView textView3 = this.textView;
            if (textView3 == null) {
                Intrinsics.m151734B("textView");
                textView3 = null;
            }
            ViewExtensionsKt.m108795p(textView3);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
            int iMo103938a = bookLoaderM103988V0.mo103938a();
            LinearLayout linearLayout2 = this.relativeLayout;
            if (linearLayout2 == null) {
                Intrinsics.m151734B("relativeLayout");
                linearLayout2 = null;
            }
            View viewInflate = layoutInflaterFrom.inflate(iMo103938a, (ViewGroup) linearLayout2, false);
            LinearLayout linearLayout3 = this.relativeLayout;
            if (linearLayout3 == null) {
                Intrinsics.m151734B("relativeLayout");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.addView(viewInflate);
            try {
                Intrinsics.m151741g(viewInflate);
                bookLoaderM103988V0.mo103939b(file, this, viewInflate, (String) m103984R0().invoke());
            } catch (BookException e3) {
                e3.printStackTrace();
                mo102099r(e3.getErrorMessage());
            } catch (ZipException e4) {
                e4.printStackTrace();
                String message = e4.getMessage();
                if (message == null) {
                    message = "ZipException";
                }
                mo102099r(message);
            }
            return Unit.f175455a;
        }
        FileSystemStateManager fileSystemStateManagerM103980N0 = m103980N0();
        DirectoriesManager directoriesManagerM103977K0 = m103977K0();
        loadActivity$openFile$1.f111064l = this;
        loadActivity$openFile$1.f111067o = 1;
        objM108285d = fileSystemStateManagerM103980N0.m108285d(file, directoriesManagerM103977K0, loadActivity$openFile$1);
        if (objM108285d == objF) {
            return objF;
        }
        loadActivity = this;
        File file2 = (File) objM108285d;
        if (file2.isDirectory()) {
            Router.DefaultImpls.m108934c(loadActivity.m103986T0(), DestinationActivity.Files.f117279b, BundleKt.m27422b(TuplesKt.m150704a("CURRENT_PATH", file2.getAbsolutePath())), false, false, null, 28, null);
            loadActivity.finish();
            return Unit.f175455a;
        }
        loadActivity$openFile$1.f111064l = null;
        loadActivity$openFile$1.f111067o = 2;
        if (loadActivity.m103970b1(file2, loadActivity$openFile$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public static final Unit m103971c1(LoadActivity loadActivity) {
        Uri data = loadActivity.getIntent().getData();
        if (data != null) {
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(loadActivity), null, null, new LoadActivity$openFile$2$1$1(loadActivity, data, null), 3, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public static final void m103972d1(LoadActivity loadActivity, Boolean bool) {
        if (bool.booleanValue()) {
            loadActivity.m103967Y0(loadActivity.getIntent().getData());
            return;
        }
        TextView textView = loadActivity.textView;
        if (textView == null) {
            Intrinsics.m151734B("textView");
            textView = null;
        }
        textView.setText(loadActivity.getString(com.kursx.smartbook.shared.R.string.f117902w6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: e1 */
    public final Object m103973e1(Uri uri, Continuation continuation) {
        LoadActivity$redirect$1 loadActivity$redirect$1;
        LoadActivity loadActivity;
        Throwable cause;
        String message;
        if (continuation instanceof LoadActivity$redirect$1) {
            loadActivity$redirect$1 = (LoadActivity$redirect$1) continuation;
            int i3 = loadActivity$redirect$1.f111074o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loadActivity$redirect$1.f111074o = i3 - Integer.MIN_VALUE;
            } else {
                loadActivity$redirect$1 = new LoadActivity$redirect$1(this, continuation);
            }
        } else {
            loadActivity$redirect$1 = new LoadActivity$redirect$1(this, continuation);
        }
        Object objM101081c = loadActivity$redirect$1.f111072m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = loadActivity$redirect$1.f111074o;
        String str = "";
        if (i4 == 0) {
            ResultKt.m150695b(objM101081c);
            try {
                ContentManager contentManager = ContentManager.f107101a;
                Function1 function1 = new Function1() { // from class: com.kursx.smartbook.load.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoadActivity.m103974f1(this.f111138b, (String) obj);
                    }
                };
                loadActivity$redirect$1.f111071l = this;
                loadActivity$redirect$1.f111074o = 1;
                objM101081c = contentManager.m101081c(uri, this, function1, loadActivity$redirect$1);
                if (objM101081c == objF) {
                    return objF;
                }
                loadActivity = this;
            } catch (FileNotFoundException unused) {
                loadActivity = this;
                Toast.makeText(loadActivity.getApplicationContext(), loadActivity.getString(com.kursx.smartbook.shared.R.string.f117685Z0), 0).show();
            } catch (IOException e3) {
                e = e3;
                loadActivity = this;
                e.printStackTrace();
                Context applicationContext = loadActivity.getApplicationContext();
                String message2 = e.getMessage();
                cause = e.getCause();
                if (cause != null) {
                    str = message;
                }
                Toast.makeText(applicationContext, "IOException: " + message2 + " " + str, 0).show();
            } catch (IllegalStateException e4) {
                e = e4;
                loadActivity = this;
                e.printStackTrace();
                Toast.makeText(loadActivity.getApplicationContext(), e.getMessage(), 0).show();
            } catch (SecurityException e5) {
                e = e5;
                loadActivity = this;
                e.printStackTrace();
                Context applicationContext2 = loadActivity.getApplicationContext();
                String string = loadActivity.getString(com.kursx.smartbook.shared.R.string.f117514G0);
                Intrinsics.m151743i(string, "getString(...)");
                String str2 = String.format(string, Arrays.copyOf(new Object[]{""}, 1));
                Intrinsics.m151743i(str2, "format(...)");
                Toast.makeText(applicationContext2, str2, 0).show();
            } catch (Throwable th) {
                th = th;
                loadActivity = this;
                Toast.makeText(loadActivity.getApplicationContext(), com.kursx.smartbook.shared.R.string.f117554K4, 0).show();
                LoggerKt.m108356c(th, null, 2, null);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            loadActivity = (LoadActivity) loadActivity$redirect$1.f111071l;
            try {
                ResultKt.m150695b(objM101081c);
            } catch (FileNotFoundException unused2) {
                Toast.makeText(loadActivity.getApplicationContext(), loadActivity.getString(com.kursx.smartbook.shared.R.string.f117685Z0), 0).show();
            } catch (IOException e6) {
                e = e6;
                e.printStackTrace();
                Context applicationContext3 = loadActivity.getApplicationContext();
                String message3 = e.getMessage();
                cause = e.getCause();
                if (cause != null && (message = cause.getMessage()) != null) {
                    str = message;
                }
                Toast.makeText(applicationContext3, "IOException: " + message3 + " " + str, 0).show();
            } catch (IllegalStateException e7) {
                e = e7;
                e.printStackTrace();
                Toast.makeText(loadActivity.getApplicationContext(), e.getMessage(), 0).show();
            } catch (SecurityException e8) {
                e = e8;
                e.printStackTrace();
                Context applicationContext4 = loadActivity.getApplicationContext();
                String string2 = loadActivity.getString(com.kursx.smartbook.shared.R.string.f117514G0);
                Intrinsics.m151743i(string2, "getString(...)");
                String str3 = String.format(string2, Arrays.copyOf(new Object[]{""}, 1));
                Intrinsics.m151743i(str3, "format(...)");
                Toast.makeText(applicationContext4, str3, 0).show();
            } catch (Throwable th2) {
                th = th2;
                Toast.makeText(loadActivity.getApplicationContext(), com.kursx.smartbook.shared.R.string.f117554K4, 0).show();
                LoggerKt.m108356c(th, null, 2, null);
            }
        }
        File file = (File) objM101081c;
        if (file != null) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(FileExtensionsKt.m101104a(file, loadActivity));
            intent.addFlags(1);
            loadActivity.startActivity(Intent.createChooser(intent, loadActivity.getString(com.kursx.smartbook.shared.R.string.f117675Y)));
            return Boxing.m151433a(true);
        }
        return Boxing.m151433a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public static final File m103974f1(LoadActivity loadActivity, String fileName) {
        Intrinsics.m151744j(fileName, "fileName");
        return new File(loadActivity.getCacheDir(), fileName);
    }

    /* JADX INFO: renamed from: J0 */
    public final DatabaseHelper m103976J0() {
        DatabaseHelper databaseHelper = this.dbHelper;
        if (databaseHelper != null) {
            return databaseHelper;
        }
        Intrinsics.m151734B("dbHelper");
        return null;
    }

    /* JADX INFO: renamed from: K0 */
    public final DirectoriesManager m103977K0() {
        DirectoriesManager directoriesManager = this.directoriesManager;
        if (directoriesManager != null) {
            return directoriesManager;
        }
        Intrinsics.m151734B("directoriesManager");
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public final EpubLoader m103978L0() {
        EpubLoader epubLoader = this.epubLoader;
        if (epubLoader != null) {
            return epubLoader;
        }
        Intrinsics.m151734B("epubLoader");
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    public final FB2Loader m103979M0() {
        FB2Loader fB2Loader = this.fB2Loader;
        if (fB2Loader != null) {
            return fB2Loader;
        }
        Intrinsics.m151734B("fB2Loader");
        return null;
    }

    /* JADX INFO: renamed from: N0 */
    public final FileSystemStateManager m103980N0() {
        FileSystemStateManager fileSystemStateManager = this.fileSystemStateManager;
        if (fileSystemStateManager != null) {
            return fileSystemStateManager;
        }
        Intrinsics.m151734B("fileSystemStateManager");
        return null;
    }

    /* JADX INFO: renamed from: O0 */
    public final FilesManager m103981O0() {
        FilesManager filesManager = this.filesManager;
        if (filesManager != null) {
            return filesManager;
        }
        Intrinsics.m151734B("filesManager");
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public final NetworkManager m103982P0() {
        NetworkManager networkManager = this.networkManager;
        if (networkManager != null) {
            return networkManager;
        }
        Intrinsics.m151734B("networkManager");
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public final PdfDialog m103983Q0() {
        PdfDialog pdfDialog = this.pdfDialog;
        if (pdfDialog != null) {
            return pdfDialog;
        }
        Intrinsics.m151734B("pdfDialog");
        return null;
    }

    /* JADX INFO: renamed from: R0 */
    public final PreferredLanguage m103984R0() {
        PreferredLanguage preferredLanguage = this.preferredLanguage;
        if (preferredLanguage != null) {
            return preferredLanguage;
        }
        Intrinsics.m151734B("preferredLanguage");
        return null;
    }

    /* JADX INFO: renamed from: S0 */
    public final FirebaseRemoteConfig m103985S0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public final Router m103986T0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public final SBLoader m103987U0() {
        SBLoader sBLoader = this.sbLoader;
        if (sBLoader != null) {
            return sBLoader;
        }
        Intrinsics.m151734B("sbLoader");
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public final SBZipLoader m103988V0() {
        SBZipLoader sBZipLoader = this.sbZipLoader;
        if (sBZipLoader != null) {
            return sBZipLoader;
        }
        Intrinsics.m151734B("sbZipLoader");
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    public final Server m103989W0() {
        Server server = this.server;
        if (server != null) {
            return server;
        }
        Intrinsics.m151734B(C14330zk.f104882a);
        return null;
    }

    /* JADX INFO: renamed from: X0 */
    public final StringResource m103990X0() {
        StringResource stringResource = this.stringResource;
        if (stringResource != null) {
            return stringResource;
        }
        Intrinsics.m151734B("stringResource");
        return null;
    }

    @Override // com.kursx.smartbook.load.Hilt_LoadActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String strM101080b;
        super.onCreate(savedInstanceState);
        Uri data = getIntent().getData();
        if (data != null && Intrinsics.m151739e(data.getScheme(), "content") && (strM101080b = ContentManager.f107101a.m101080b(data, this)) != null) {
            FileExtension[] fileExtensionArr = (FileExtension[]) ArraysKt.m150855J(FileExtension.INSTANCE.m101045a(), FileExtension.PDF);
            if (!StringExtensionsKt.m108763b(strM101080b, (FileExtension[]) Arrays.copyOf(fileExtensionArr, fileExtensionArr.length))) {
                BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new LoadActivity$onCreate$1$1(this, data, null), 3, null);
                return;
            }
        }
        setContentView(R.layout.f111092a);
        m103980N0().m108287f();
        this.progressBar = (ProgressBar) findViewById(R.id.f111076b);
        this.textView = (TextView) findViewById(R.id.f111078d);
        this.relativeLayout = (LinearLayout) findViewById(R.id.f111077c);
        ActivityExtensionsKt.m108698e(this, R.id.f111075a).setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.load.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoadActivity.m103969a1(this.f111098b, view);
            }
        });
        m103967Y0(getIntent().getData());
    }
}
