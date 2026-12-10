package com.kursx.smartbook.books;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.view.ComponentActivity;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContract;
import androidx.view.result.contract.ActivityResultContracts;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.ActivityViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.ads.banner.BannerAds;
import com.kursx.smartbook.books.databinding.ActivityBooksBinding;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.export.reword.RewordBannerFragment;
import com.kursx.smartbook.imports.BookImportsDialog;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.ThumbnailDrawer;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PdfDialog;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.BookSitesInitializer;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000°\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0002ö\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J-\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010#\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\u0004JC\u00103\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\u00050\u0005012\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010(0-2\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0/H\u0016¢\u0006\u0004\b3\u00104R&\u0010<\u001a\u0006\u0012\u0002\b\u0003058\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010T\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010[\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010c\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010k\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010s\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010{\u001a\u00020t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR&\u0010\u0083\u0001\u001a\u00020|8\u0006@\u0006X\u0087.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R0\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u0084\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u0093\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u009b\u0001\u001a\u00030\u0094\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R*\u0010£\u0001\u001a\u00030\u009c\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R*\u0010«\u0001\u001a\u00030¤\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R)\u0010²\u0001\u001a\u00030¬\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\u0014\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R)\u0010¹\u0001\u001a\u00030³\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b,\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R*\u0010Á\u0001\u001a\u00030º\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R*\u0010É\u0001\u001a\u00030Â\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R*\u0010Ñ\u0001\u001a\u00030Ê\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R*\u0010Ù\u0001\u001a\u00030Ò\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001\"\u0006\b×\u0001\u0010Ø\u0001R*\u0010á\u0001\u001a\u00030Ú\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R!\u0010ç\u0001\u001a\u00030â\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bã\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R%\u0010ê\u0001\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\u001a0\u001a018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R \u0010ï\u0001\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bë\u0001\u0010ì\u0001\u001a\u0006\bí\u0001\u0010î\u0001R\u001b\u0010ò\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R\u001f\u0010õ\u0001\u001a\t\u0012\u0004\u0012\u00020\t0ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b3\u0010ô\u0001¨\u0006÷\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/books/BooksActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "Lcom/kursx/smartbook/books/BooksMvpView;", "<init>", "()V", "", "y1", "Landroid/app/Activity;", "activity", "", "dialog", "Q0", "(Landroid/app/Activity;Z)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "K", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "y", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "L", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", C14170v8.h.f104203u0, "j0", C13832nb.f102296q, "Landroid/net/Uri;", "uri", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;)V", "z", "Landroidx/activity/result/contract/ActivityResultContract;", "contract", "Landroidx/activity/result/ActivityResultCallback;", "callback", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "J", "(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "j", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "X0", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "v1", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "bottomSheetBehavior", "Lcom/kursx/smartbook/books/ImportClickListener;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/books/ImportClickListener;", "getImportClickListener", "()Lcom/kursx/smartbook/books/ImportClickListener;", "w1", "(Lcom/kursx/smartbook/books/ImportClickListener;)V", "importClickListener", "Lcom/kursx/smartbook/shared/PdfDialog;", "l", "Lcom/kursx/smartbook/shared/PdfDialog;", "b1", "()Lcom/kursx/smartbook/shared/PdfDialog;", "setPdfDialog", "(Lcom/kursx/smartbook/shared/PdfDialog;)V", "pdfDialog", "Lcom/kursx/smartbook/ads/banner/BannerAds;", "m", "Lcom/kursx/smartbook/ads/banner/BannerAds;", "S0", "()Lcom/kursx/smartbook/ads/banner/BannerAds;", "setAds", "(Lcom/kursx/smartbook/ads/banner/BannerAds;)V", AbstractC16378b.JSON_KEY_ADS, "Lcom/kursx/smartbook/db/DatabaseHelper;", "Lcom/kursx/smartbook/db/DatabaseHelper;", "Y0", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDbHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "dbHelper", "Lcom/kursx/smartbook/common/files/FilesManager;", "o", "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/prefs/Preferences;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/prefs/Preferences;", "c1", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/db/ThumbnailDrawer;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/db/ThumbnailDrawer;", "getThumbnailDrawer", "()Lcom/kursx/smartbook/db/ThumbnailDrawer;", "setThumbnailDrawer", "(Lcom/kursx/smartbook/db/ThumbnailDrawer;)V", "thumbnailDrawer", "Lcom/kursx/smartbook/books/BooksAdapter;", "r", "Lcom/kursx/smartbook/books/BooksAdapter;", "R0", "()Lcom/kursx/smartbook/books/BooksAdapter;", "setAdapter", "(Lcom/kursx/smartbook/books/BooksAdapter;)V", "adapter", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "s", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/books/BooksMvpPresenter;", "t", "Lcom/kursx/smartbook/books/BooksMvpPresenter;", "d1", "()Lcom/kursx/smartbook/books/BooksMvpPresenter;", "setPresenter", "(Lcom/kursx/smartbook/books/BooksMvpPresenter;)V", "presenter", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "u", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "W0", "()Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "setBookStatisticsRepository", "(Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;)V", "bookStatisticsRepository", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "v", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/shared/FileSystemStateManager;", "w", "Lcom/kursx/smartbook/shared/FileSystemStateManager;", "Z0", "()Lcom/kursx/smartbook/shared/FileSystemStateManager;", "setFileSystemStateManager", "(Lcom/kursx/smartbook/shared/FileSystemStateManager;)V", "fileSystemStateManager", "Lcom/kursx/smartbook/server/Server;", "x", "Lcom/kursx/smartbook/server/Server;", "g1", "()Lcom/kursx/smartbook/server/Server;", "setServer", "(Lcom/kursx/smartbook/server/Server;)V", C14330zk.f104882a, "Lcom/kursx/smartbook/server/Backends;", "Lcom/kursx/smartbook/server/Backends;", "getBackends", "()Lcom/kursx/smartbook/server/Backends;", "setBackends", "(Lcom/kursx/smartbook/server/Backends;)V", "backends", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "getAnalytics", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/shared/routing/Router;", "A", "Lcom/kursx/smartbook/shared/routing/Router;", "f1", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "B", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "getRegionManager", "()Lcom/kursx/smartbook/shared/RegionManagerImpl;", "setRegionManager", "(Lcom/kursx/smartbook/shared/RegionManagerImpl;)V", "regionManager", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "C", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "T0", "()Lcom/kursx/smartbook/export/anki/AnkiApi;", "setAnkiApi", "(Lcom/kursx/smartbook/export/anki/AnkiApi;)V", "ankiApi", "Lcom/kursx/smartbook/shared/interfaces/BookSitesInitializer;", "D", "Lcom/kursx/smartbook/shared/interfaces/BookSitesInitializer;", "V0", "()Lcom/kursx/smartbook/shared/interfaces/BookSitesInitializer;", "setBookSitesInitializer", "(Lcom/kursx/smartbook/shared/interfaces/BookSitesInitializer;)V", "bookSitesInitializer", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "E", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "e1", "()Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "setReadingTimeRepository", "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "readingTimeRepository", "Lcom/kursx/smartbook/books/databinding/ActivityBooksBinding;", "F", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "U0", "()Lcom/kursx/smartbook/books/databinding/ActivityBooksBinding;", "binding", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Landroidx/activity/result/ActivityResultLauncher;", "permissionLauncher", "H", "Lkotlin/Lazy;", "a1", "()Ljava/lang/String;", "interfaceLanguage", "I", "Ljava/lang/String;", AppLovinEventTypes.USER_EXECUTED_SEARCH, "", "Ljava/util/List;", "filters", "Companion", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class BooksActivity extends Hilt_BooksActivity implements BooksMvpView {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public AnkiApi ankiApi;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public BookSitesInitializer bookSitesInitializer;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final ViewBindingProperty binding = ActivityViewBindings.m42689a(this, UtilsKt.m42738a(), new Function1<BooksActivity, ActivityBooksBinding>() { // from class: com.kursx.smartbook.books.BooksActivity$special$$inlined$viewBindingActivity$default$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ViewBinding invoke(ComponentActivity activity) {
            Intrinsics.m151744j(activity, "activity");
            return ActivityBooksBinding.m100572a(UtilsKt.m42739b(activity));
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final ActivityResultLauncher permissionLauncher;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final Lazy interfaceLanguage;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private String search;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private List filters;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public BottomSheetBehavior bottomSheetBehavior;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ImportClickListener importClickListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public PdfDialog pdfDialog;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public BannerAds ads;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public DatabaseHelper dbHelper;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ThumbnailDrawer thumbnailDrawer;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public BooksAdapter adapter;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public BooksMvpPresenter presenter;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public FileSystemStateManager fileSystemStateManager;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public Server server;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Backends backends;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: L */
    static final /* synthetic */ KProperty[] f106129L = {Reflection.m151775j(new PropertyReference1Impl(BooksActivity.class, "binding", "getBinding()Lcom/kursx/smartbook/books/databinding/ActivityBooksBinding;", 0))};

    public BooksActivity() {
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.kursx.smartbook.books.s
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                BooksActivity.m100465u1(this.f106370b, (Boolean) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.permissionLauncher = activityResultLauncherRegisterForActivityResult;
        this.interfaceLanguage = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.books.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BooksActivity.m100450h1(this.f106371b);
            }
        });
        this.filters = CollectionsKt.m151042n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A1 */
    public static final Unit m100430A1(final BooksActivity booksActivity, BookEntity bookEntity, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        MvpView.DefaultImpls.m108891d(booksActivity, new BooksActivity$showReadDialog$2$1(booksActivity, bookEntity, null), new Function1() { // from class: com.kursx.smartbook.books.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BooksActivity.m100432B1(this.f106372b, (Job) obj);
            }
        }, false, 4, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B1 */
    public static final Unit m100432B1(BooksActivity booksActivity, Job it) {
        Intrinsics.m151744j(it, "it");
        booksActivity.mo100475K();
        booksActivity.mo100476L();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: Q0 */
    private final boolean m100447Q0(Activity activity, boolean dialog) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33 || i3 < 23 || activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        if (!dialog) {
            return false;
        }
        activity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, 0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public final ActivityBooksBinding m100448U0() {
        return (ActivityBooksBinding) this.binding.getValue(this, f106129L[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public final String m100449a1() {
        return (String) this.interfaceLanguage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public static final String m100450h1(BooksActivity booksActivity) {
        return booksActivity.getString(com.kursx.smartbook.shared.R.string.f117907x2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public static final boolean m100451i1(BooksActivity booksActivity, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        if (!Util.f118038a.m108587b(booksActivity, booksActivity.permissionLauncher)) {
            return true;
        }
        booksActivity.m100471y1();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public static final boolean m100452j1(BooksActivity booksActivity) {
        booksActivity.search = null;
        booksActivity.mo100475K();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public static final void m100453k1(BooksActivity booksActivity, View view) {
        booksActivity.mo100492j0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l1 */
    public static final Unit m100454l1(BooksActivity booksActivity, MenuItem menuItem, MenuItem menuItem2, MenuItem menuItem3) {
        booksActivity.filters = CollectionsKt.m151045q(Boolean.valueOf(menuItem.isChecked()), Boolean.valueOf(menuItem2.isChecked()), Boolean.valueOf(menuItem3.isChecked()));
        booksActivity.m100487c1().m104931C(SBKey.BooksFilter.f112585c, CollectionsKt.m151091E0(booksActivity.filters, StringUtils.COMMA, null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.books.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BooksActivity.m100455m1(((Boolean) obj).booleanValue());
            }
        }, 30, null));
        booksActivity.mo100475K();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public static final CharSequence m100455m1(boolean z2) {
        return String.valueOf(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n1 */
    public static final boolean m100456n1(MenuItem menuItem, Function0 function0, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        menuItem.setChecked(!menuItem.isChecked());
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o1 */
    public static final boolean m100457o1(MenuItem menuItem, Function0 function0, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        menuItem.setChecked(!menuItem.isChecked());
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p1 */
    public static final boolean m100458p1(MenuItem menuItem, Function0 function0, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        menuItem.setChecked(!menuItem.isChecked());
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public static final boolean m100459q1(BooksActivity booksActivity, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        booksActivity.m100490f1().mo104100e(new Intent(booksActivity, (Class<?>) BookmarksActivity.class), false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r1 */
    public static final void m100460r1(BooksActivity booksActivity, View view) {
        FragmentManager supportFragmentManager = booksActivity.getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = supportFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        fragmentTransactionM31024q.m31132b(R.id.f106253D, new BookImportsDialog());
        fragmentTransactionM31024q.mo30758j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s1 */
    public static final void m100461s1(BooksActivity booksActivity, View view) {
        AppCompatButton activityBooksButton = booksActivity.m100448U0().f106320b;
        Intrinsics.m151743i(activityBooksButton, "activityBooksButton");
        ViewExtensionsKt.m108795p(activityBooksButton);
        MaterialCardView sites = booksActivity.m100448U0().f106330l;
        Intrinsics.m151743i(sites, "sites");
        ViewExtensionsKt.m108797r(sites);
        BookSitesInitializer bookSitesInitializerM100480V0 = booksActivity.m100480V0();
        TextView smartBook = booksActivity.m100448U0().f106331m;
        Intrinsics.m151743i(smartBook, "smartBook");
        TextView gutenberg = booksActivity.m100448U0().f106327i;
        Intrinsics.m151743i(gutenberg, "gutenberg");
        TextView royalllib = booksActivity.m100448U0().f106329k;
        Intrinsics.m151743i(royalllib, "royalllib");
        bookSitesInitializerM100480V0.mo100397a(smartBook, gutenberg, royalllib);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t1 */
    public static final void m100463t1(BooksActivity booksActivity, View view) {
        booksActivity.m100482X0().m75251f(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u1 */
    public static final void m100465u1(BooksActivity booksActivity, Boolean bool) {
        if (bool.booleanValue()) {
            booksActivity.m100471y1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x1 */
    public static final Unit m100469x1(BooksActivity booksActivity, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        Router.DefaultImpls.m108934c(booksActivity.m100490f1(), DestinationActivity.Statistics.f117287b, null, false, false, null, 30, null);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: y1 */
    private final void m100471y1() {
        Router.DefaultImpls.m108934c(m100490f1(), DestinationActivity.Files.f117279b, null, false, false, null, 30, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new BooksActivity$showFilesActivity$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z1 */
    public static final Unit m100473z1(BooksActivity booksActivity, BookEntity bookEntity, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(booksActivity), null, null, new BooksActivity$showReadDialog$1$1(booksActivity, bookEntity, null), 3, null);
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.books.BooksMvpView
    /* JADX INFO: renamed from: J */
    public ActivityResultLauncher mo100474J(ActivityResultContract contract, ActivityResultCallback callback) {
        Intrinsics.m151744j(contract, "contract");
        Intrinsics.m151744j(callback, "callback");
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = super.registerForActivityResult(contract, callback);
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        return activityResultLauncherRegisterForActivityResult;
    }

    @Override // com.kursx.smartbook.books.BooksMvpView
    /* JADX INFO: renamed from: K */
    public void mo100475K() {
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), Dispatchers.m158454b(), null, new BooksActivity$initBooks$1(this, null), 2, null);
    }

    @Override // com.kursx.smartbook.books.BooksMvpView
    /* JADX INFO: renamed from: L */
    public void mo100476L() {
        MaterialDialog materialDialogM43403v;
        MaterialDialog materialDialogM43401q;
        Preferences preferencesM100487c1 = m100487c1();
        SBKey.BOOK_TO_STATISTICS_DIALOG book_to_statistics_dialog = SBKey.BOOK_TO_STATISTICS_DIALOG.f112582c;
        if (preferencesM100487c1.m104950k(book_to_statistics_dialog, false)) {
            return;
        }
        m100487c1().m104932D(book_to_statistics_dialog, true);
        DialogBuilder dialogBuilder = DialogBuilder.f117290a;
        String string = getString(com.kursx.smartbook.shared.R.string.f117504F);
        Intrinsics.m151743i(string, "getString(...)");
        MaterialDialog materialDialogM108236g = dialogBuilder.m108236g(this, string);
        if (materialDialogM108236g == null || (materialDialogM43403v = MaterialDialog.m43403v(materialDialogM108236g, Integer.valueOf(com.kursx.smartbook.shared.R.string.f117893v6), null, new Function1() { // from class: com.kursx.smartbook.books.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BooksActivity.m100469x1(this.f106373b, (MaterialDialog) obj);
            }
        }, 2, null)) == null || (materialDialogM43401q = MaterialDialog.m43401q(materialDialogM43403v, Integer.valueOf(com.kursx.smartbook.shared.R.string.f117724d0), null, null, 6, null)) == null) {
            return;
        }
        materialDialogM43401q.show();
    }

    /* JADX INFO: renamed from: R0 */
    public final BooksAdapter m100477R0() {
        BooksAdapter booksAdapter = this.adapter;
        if (booksAdapter != null) {
            return booksAdapter;
        }
        Intrinsics.m151734B("adapter");
        return null;
    }

    /* JADX INFO: renamed from: S0 */
    public final BannerAds m100478S0() {
        BannerAds bannerAds = this.ads;
        if (bannerAds != null) {
            return bannerAds;
        }
        Intrinsics.m151734B(AbstractC16378b.JSON_KEY_ADS);
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public final AnkiApi m100479T0() {
        AnkiApi ankiApi = this.ankiApi;
        if (ankiApi != null) {
            return ankiApi;
        }
        Intrinsics.m151734B("ankiApi");
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public final BookSitesInitializer m100480V0() {
        BookSitesInitializer bookSitesInitializer = this.bookSitesInitializer;
        if (bookSitesInitializer != null) {
            return bookSitesInitializer;
        }
        Intrinsics.m151734B("bookSitesInitializer");
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    public final BookStatisticsRepository m100481W0() {
        BookStatisticsRepository bookStatisticsRepository = this.bookStatisticsRepository;
        if (bookStatisticsRepository != null) {
            return bookStatisticsRepository;
        }
        Intrinsics.m151734B("bookStatisticsRepository");
        return null;
    }

    /* JADX INFO: renamed from: X0 */
    public final BottomSheetBehavior m100482X0() {
        BottomSheetBehavior bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        Intrinsics.m151734B("bottomSheetBehavior");
        return null;
    }

    /* JADX INFO: renamed from: Y0 */
    public final DatabaseHelper m100483Y0() {
        DatabaseHelper databaseHelper = this.dbHelper;
        if (databaseHelper != null) {
            return databaseHelper;
        }
        Intrinsics.m151734B("dbHelper");
        return null;
    }

    /* JADX INFO: renamed from: Z0 */
    public final FileSystemStateManager m100484Z0() {
        FileSystemStateManager fileSystemStateManager = this.fileSystemStateManager;
        if (fileSystemStateManager != null) {
            return fileSystemStateManager;
        }
        Intrinsics.m151734B("fileSystemStateManager");
        return null;
    }

    @Override // com.kursx.smartbook.books.BooksMvpView
    /* JADX INFO: renamed from: b */
    public void mo100485b(Uri uri) {
        Intrinsics.m151744j(uri, "uri");
        m100482X0().m75251f(5);
        Router.DefaultImpls.m108934c(m100490f1(), DestinationActivity.Load.f117281b, null, false, false, uri, 14, null);
    }

    /* JADX INFO: renamed from: b1 */
    public final PdfDialog m100486b1() {
        PdfDialog pdfDialog = this.pdfDialog;
        if (pdfDialog != null) {
            return pdfDialog;
        }
        Intrinsics.m151734B("pdfDialog");
        return null;
    }

    /* JADX INFO: renamed from: c1 */
    public final Preferences m100487c1() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: d1 */
    public final BooksMvpPresenter m100488d1() {
        BooksMvpPresenter booksMvpPresenter = this.presenter;
        if (booksMvpPresenter != null) {
            return booksMvpPresenter;
        }
        Intrinsics.m151734B("presenter");
        return null;
    }

    /* JADX INFO: renamed from: e1 */
    public final ReadingTimeRepository m100489e1() {
        ReadingTimeRepository readingTimeRepository = this.readingTimeRepository;
        if (readingTimeRepository != null) {
            return readingTimeRepository;
        }
        Intrinsics.m151734B("readingTimeRepository");
        return null;
    }

    /* JADX INFO: renamed from: f1 */
    public final Router m100490f1() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: g1 */
    public final Server m100491g1() {
        Server server = this.server;
        if (server != null) {
            return server;
        }
        Intrinsics.m151734B(C14330zk.f104882a);
        return null;
    }

    @Override // com.kursx.smartbook.shared.BaseActivity
    /* JADX INFO: renamed from: j0 */
    public void mo100492j0() {
        super.mo100492j0();
        Router.DefaultImpls.m108934c(m100490f1(), DestinationActivity.Main.f117282b, null, false, false, null, 30, null);
    }

    @Override // com.kursx.smartbook.books.BooksMvpView
    /* JADX INFO: renamed from: n */
    public void mo100493n() {
        PdfDialog pdfDialogM100486b1 = m100486b1();
        String string = getString(com.kursx.smartbook.shared.R.string.f117834p1);
        Intrinsics.m151743i(string, "getString(...)");
        PdfDialog.m108373h(pdfDialogM100486b1, this, string, android.R.string.ok, null, 8, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != 1) {
            super.onActivityResult(requestCode, resultCode, data);
            return;
        }
        ArrayList arrayListM108286e = m100484Z0().m108286e();
        if (arrayListM108286e.isEmpty() || !m100447Q0(this, true)) {
            return;
        }
        if (arrayListM108286e.size() == 1) {
            Router.DefaultImpls.m108934c(m100490f1(), DestinationActivity.Load.f117281b, null, false, false, Uri.fromFile((File) CollectionsKt.m151148u0(arrayListM108286e)), 14, null);
        } else {
            m100471y1();
        }
    }

    @Override // com.kursx.smartbook.books.Hilt_BooksActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f106294b);
        SoftKeysPanel softKeysPanel = SoftKeysPanel.f117961a;
        RelativeLayout root = m100448U0().getRoot();
        Intrinsics.m151743i(root, "getRoot(...)");
        softKeysPanel.m108477m(this, root);
        List listO0 = StringsKt.m157995O0(m100487c1().m104947h(SBKey.BooksFilter.f112585c, "true,true,true"), new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listO0, 10));
        Iterator it = listO0.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(Boolean.parseBoolean((String) it.next())));
        }
        this.filters = arrayList;
        Toolbar toolbar = m100448U0().f106332n;
        if (Build.VERSION.SDK_INT > 28) {
            toolbar.getMenu().findItem(R.id.f106259J).setVisible(false);
        }
        final MenuItem menuItemFindItem = toolbar.getMenu().findItem(R.id.f106258I);
        final MenuItem menuItemFindItem2 = toolbar.getMenu().findItem(R.id.f106261L);
        final MenuItem menuItemFindItem3 = toolbar.getMenu().findItem(R.id.f106254E);
        menuItemFindItem.setChecked(((Boolean) this.filters.get(0)).booleanValue());
        menuItemFindItem2.setChecked(((Boolean) this.filters.get(1)).booleanValue());
        menuItemFindItem3.setChecked(((Boolean) this.filters.get(2)).booleanValue());
        final Function0 function0 = new Function0() { // from class: com.kursx.smartbook.books.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BooksActivity.m100454l1(this.f106378b, menuItemFindItem, menuItemFindItem2, menuItemFindItem3);
            }
        };
        menuItemFindItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.books.b0
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return BooksActivity.m100456n1(menuItemFindItem, function0, menuItem);
            }
        });
        menuItemFindItem2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.books.c0
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return BooksActivity.m100457o1(menuItemFindItem2, function0, menuItem);
            }
        });
        menuItemFindItem3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.books.d0
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return BooksActivity.m100458p1(menuItemFindItem3, function0, menuItem);
            }
        });
        toolbar.getMenu().findItem(R.id.f106288v).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.books.e0
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return BooksActivity.m100459q1(this.f106340a, menuItem);
            }
        });
        toolbar.getMenu().findItem(R.id.f106259J).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.books.f0
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return BooksActivity.m100451i1(this.f106342a, menuItem);
            }
        });
        View actionView = toolbar.getMenu().findItem(R.id.f106267a).getActionView();
        Intrinsics.m151742h(actionView, "null cannot be cast to non-null type androidx.appcompat.widget.SearchView");
        SearchView searchView = (SearchView) actionView;
        searchView.setOnCloseListener(new SearchView.OnCloseListener() { // from class: com.kursx.smartbook.books.n
            @Override // androidx.appcompat.widget.SearchView.OnCloseListener
            /* JADX INFO: renamed from: a */
            public final boolean mo1759a() {
                return BooksActivity.m100452j1(this.f106366a);
            }
        });
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.kursx.smartbook.books.BooksActivity$onCreate$3$7
            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            /* JADX INFO: renamed from: a */
            public boolean mo1760a(String newText) {
                Intrinsics.m151744j(newText, "newText");
                BooksActivity booksActivity = this.f106169a;
                if (StringsKt.m158041n0(newText)) {
                    newText = null;
                }
                booksActivity.search = newText;
                this.f106169a.mo100475K();
                return true;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            /* JADX INFO: renamed from: b */
            public boolean mo1761b(String query) {
                Intrinsics.m151744j(query, "query");
                return false;
            }
        });
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.books.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BooksActivity.m100453k1(this.f106367b, view);
            }
        });
        m100488d1().mo108886l(this);
        if (m100487c1().m104950k(SBKey.APP_DISSMISSED.f112571c, false) || RewordBannerFragment.INSTANCE.m102779a(this, m100479T0())) {
            BannerAds bannerAdsM100478S0 = m100478S0();
            View viewFindViewById = findViewById(R.id.f106269c);
            Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
            bannerAdsM100478S0.mo100095d((FrameLayout) viewFindViewById, true);
        }
        if (ExtensionsKt.m108735g()) {
            ExtendedFloatingActionButton add = m100448U0().f106321c;
            Intrinsics.m151743i(add, "add");
            ViewExtensionsKt.m108795p(add);
            m100448U0().f106320b.setText(com.kursx.smartbook.shared.R.string.f117713c);
            m100448U0().f106320b.setCompoundDrawables(null, null, null, null);
            m100448U0().f106320b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.books.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BooksActivity.m100460r1(this.f106368b, view);
                }
            });
        } else {
            m100448U0().f106320b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.books.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BooksActivity.m100461s1(this.f106369b, view);
                }
            });
        }
        setTitle(com.kursx.smartbook.shared.R.string.f117567M);
        View viewM108698e = ActivityExtensionsKt.m108698e(this, R.id.f106251B);
        m100495w1(new ImportClickListener(viewM108698e, this));
        View viewFindViewById2 = findViewById(R.id.f106255F);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        recyclerView.setAdapter(m100477R0());
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(getResources().getInteger(com.kursx.smartbook.res.R.integer.f114268b), 1));
        m100494v1(BottomSheetBehavior.m75218s0(viewM108698e));
        m100482X0().m75251f(5);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.kursx.smartbook.books.BooksActivity.onCreate.6
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.m151744j(recyclerView2, "recyclerView");
                BooksActivity.this.m100482X0().m75251f(5);
            }
        });
        m100448U0().f106321c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.books.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BooksActivity.m100463t1(this.f106308b, view);
            }
        });
        m100482X0().m75249e0(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.kursx.smartbook.books.BooksActivity.onCreate.8
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.m151744j(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onStateChanged(View bottomSheet, int newState) {
                Intrinsics.m151744j(bottomSheet, "bottomSheet");
                if (3 == newState) {
                    ExtendedFloatingActionButton add2 = BooksActivity.this.m100448U0().f106321c;
                    Intrinsics.m151743i(add2, "add");
                    ViewExtensionsKt.m108796q(add2);
                }
                if (newState == 5) {
                    ExtendedFloatingActionButton add3 = BooksActivity.this.m100448U0().f106321c;
                    Intrinsics.m151743i(add3, "add");
                    ViewExtensionsKt.m108797r(add3);
                }
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.m151744j(permissions, "permissions");
        Intrinsics.m151744j(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if ((grantResults.length == 0) || grantResults[0] != 0) {
            return;
        }
        m100471y1();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        mo100475K();
    }

    /* JADX INFO: renamed from: v1 */
    public final void m100494v1(BottomSheetBehavior bottomSheetBehavior) {
        Intrinsics.m151744j(bottomSheetBehavior, "<set-?>");
        this.bottomSheetBehavior = bottomSheetBehavior;
    }

    /* JADX INFO: renamed from: w1 */
    public final void m100495w1(ImportClickListener importClickListener) {
        Intrinsics.m151744j(importClickListener, "<set-?>");
        this.importClickListener = importClickListener;
    }

    @Override // com.kursx.smartbook.books.BooksMvpView
    /* JADX INFO: renamed from: y */
    public void mo100496y(final BookEntity bookEntity) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        MaterialDialog.m43403v(MaterialDialog.m43401q(MaterialDialog.m43400o(MaterialDialog.m43405y(DialogBuilder.f117290a.m108233d(this), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117695a1), null, 2, null), null, bookEntity.m101709n(m100449a1()) + "?", null, 5, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117572M4), null, new Function1() { // from class: com.kursx.smartbook.books.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BooksActivity.m100473z1(this.f106374b, bookEntity, (MaterialDialog) obj);
            }
        }, 2, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117712b8), null, new Function1() { // from class: com.kursx.smartbook.books.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BooksActivity.m100430A1(this.f106376b, bookEntity, (MaterialDialog) obj);
            }
        }, 2, null).show();
    }

    @Override // com.kursx.smartbook.books.BooksMvpView
    /* JADX INFO: renamed from: z */
    public void mo100497z() {
        Router.DefaultImpls.m108934c(m100490f1(), DestinationActivity.Parallator.f117285b, null, false, false, null, 30, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new BooksActivity$showParallator$1(this, null), 3, null);
    }
}
