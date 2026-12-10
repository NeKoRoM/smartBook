package com.kursx.smartbook.offline;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBinding;
import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14330zk;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.offline.databinding.DialogOfflineLoaderBinding;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.provider.reader_model.EpubReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Fb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.OldFb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Sb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.SbReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.TxtReaderUIState;
import com.kursx.smartbook.reader.provider.translation.XmlOfflineTranslator;
import com.kursx.smartbook.server.AutomaticTextTranslatorKt;
import com.kursx.smartbook.server.ExtensionsKt;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.BundleExtensionsKt;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000¬\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002û\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010c\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010k\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010s\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u001b\u0010y\u001a\u00020t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR$\u0010\u0081\u0001\u001a\u00020z8\u0006@\u0006X\u0087.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R*\u0010\u0089\u0001\u001a\u00030\u0082\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R*\u0010\u0091\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R1\u0010\u009a\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u0012\u0005\b\u0099\u0001\u0010\u0003\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010¢\u0001\u001a\u00030\u009b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R*\u0010ª\u0001\u001a\u00030£\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R*\u0010²\u0001\u001a\u00030«\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R*\u0010º\u0001\u001a\u00030³\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R*\u0010Â\u0001\u001a\u00030»\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R*\u0010Ê\u0001\u001a\u00030Ã\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R*\u0010Ò\u0001\u001a\u00030Ë\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0006\bÐ\u0001\u0010Ñ\u0001R*\u0010Ú\u0001\u001a\u00030Ó\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R*\u0010â\u0001\u001a\u00030Û\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001\"\u0006\bà\u0001\u0010á\u0001R*\u0010ê\u0001\u001a\u00030ã\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001\"\u0006\bè\u0001\u0010é\u0001R!\u0010ð\u0001\u001a\u00030ë\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bì\u0001\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001R\u001e\u0010\u0007\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bñ\u0001\u0010v\u001a\u0006\bò\u0001\u0010ó\u0001R-\u0010ú\u0001\u001a\u0010\u0012\u000b\u0012\t0õ\u0001¢\u0006\u0003\bö\u00010ô\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b÷\u0001\u0010v\u001a\u0006\bø\u0001\u0010ù\u0001¨\u0006ü\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/offline/OfflineLoaderDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/entities/Translator;", "translator", "Landroidx/work/Data;", "t0", "(Lcom/kursx/smartbook/entities/Direction;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/entities/Translator;)Landroidx/work/Data;", "", "c1", "(Lcom/kursx/smartbook/entities/Direction;)V", "o1", "Y0", "u0", "", "d1", "(Lcom/kursx/smartbook/db/table/BookEntity;)Z", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/translation/usecase/GoogleOfflineTranslator;", "h", "Lcom/kursx/smartbook/translation/usecase/GoogleOfflineTranslator;", "F0", "()Lcom/kursx/smartbook/translation/usecase/GoogleOfflineTranslator;", "setGoogleOfflineTranslator", "(Lcom/kursx/smartbook/translation/usecase/GoogleOfflineTranslator;)V", "googleOfflineTranslator", "Lcom/kursx/smartbook/prefs/Preferences;", "i", "Lcom/kursx/smartbook/prefs/Preferences;", "L0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "j", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "M0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/server/Server;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/server/Server;", "Q0", "()Lcom/kursx/smartbook/server/Server;", "setServer", "(Lcom/kursx/smartbook/server/Server;)V", C14330zk.f104882a, "Lcom/kursx/smartbook/db/DatabaseHelper;", "l", "Lcom/kursx/smartbook/db/DatabaseHelper;", "z0", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDatabaseHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "databaseHelper", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "m", "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/shared/routing/Router;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/routing/Router;", "N0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/StringResource;", "o", "Lcom/kursx/smartbook/shared/StringResource;", "R0", "()Lcom/kursx/smartbook/shared/StringResource;", "setStringResource", "(Lcom/kursx/smartbook/shared/StringResource;)V", "stringResource", "Lcom/kursx/smartbook/shared/NetworkManager;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/NetworkManager;", "H0", "()Lcom/kursx/smartbook/shared/NetworkManager;", "setNetworkManager", "(Lcom/kursx/smartbook/shared/NetworkManager;)V", "networkManager", "Lcom/kursx/smartbook/common/files/FilesManager;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/common/files/FilesManager;", "E0", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "r", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "A0", "()Lcom/kursx/smartbook/common/files/DirectoriesManager;", "setDirectoriesManager", "(Lcom/kursx/smartbook/common/files/DirectoriesManager;)V", "directoriesManager", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "s", "Lkotlin/Lazy;", "V0", "()Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "wordsCountViewModel", "Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;", "t", "Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;", "I0", "()Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;", "setNotTranslatableRepository", "(Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;)V", "notTranslatableRepository", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "u", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "S0", "()Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "setTextTranslationRepository", "(Lcom/kursx/smartbook/database/repository/TextTranslationRepository;)V", "textTranslationRepository", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "v", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "J0", "()Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "setOfflineTranslationRepository", "(Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;)V", "offlineTranslationRepository", "Lkotlinx/coroutines/CoroutineScope;", "w", "Lkotlinx/coroutines/CoroutineScope;", "getApplicationScope", "()Lkotlinx/coroutines/CoroutineScope;", "setApplicationScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "getApplicationScope$annotations", "applicationScope", "Landroidx/work/WorkManager;", "x", "Landroidx/work/WorkManager;", "W0", "()Landroidx/work/WorkManager;", "setWorkManager", "(Landroidx/work/WorkManager;)V", "workManager", "Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;", "y", "Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;", "C0", "()Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;", "setEpubReaderFactory", "(Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;)V", "epubReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;", "z", "Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;", "U0", "()Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;", "setTxtReaderFactory", "(Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;)V", "txtReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;", "A", "Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;", "P0", "()Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;", "setSbReaderFactory", "(Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;)V", "sbReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;", "B", "Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;", "O0", "()Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;", "setSb2ReaderFactory", "(Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;)V", "sb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;", "C", "Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;", "K0", "()Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;", "setOldFb2ReaderFactory", "(Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;)V", "oldFb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;", "D", "Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;", "D0", "()Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;", "setFb2ReaderFactory", "(Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;)V", "fb2ReaderFactory", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "E", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "w0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "F", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "B0", "()Lcom/kursx/smartbook/shared/EncrDataImpl;", "setEncrData", "(Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "encrData", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "T0", "()Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "setTranslatorApiProvider", "(Lcom/kursx/smartbook/server/api/TranslatorApiProvider;)V", "translatorApiProvider", "Lcom/kursx/smartbook/offline/databinding/DialogOfflineLoaderBinding;", "H", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "x0", "()Lcom/kursx/smartbook/offline/databinding/DialogOfflineLoaderBinding;", "binding", "I", "y0", "()Lcom/kursx/smartbook/db/table/BookEntity;", "", "Landroid/widget/TextView;", "Lkotlin/jvm/internal/EnhancedNullability;", "J", "G0", "()[Landroid/widget/TextView;", "hideableViews", "Type", "offline_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class OfflineLoaderDialog extends Hilt_OfflineLoaderDialog {

    /* JADX INFO: renamed from: K */
    static final /* synthetic */ KProperty[] f111587K = {Reflection.m151775j(new PropertyReference1Impl(OfflineLoaderDialog.class, "binding", "getBinding()Lcom/kursx/smartbook/offline/databinding/DialogOfflineLoaderBinding;", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public SbReaderUIState.Factory sbReaderFactory;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Sb2ReaderUIState.Factory sb2ReaderFactory;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public OldFb2ReaderUIState.Factory oldFb2ReaderFactory;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public Fb2ReaderUIState.Factory fb2ReaderFactory;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public EncrDataImpl encrData;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public TranslatorApiProvider translatorApiProvider;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final Lazy bookEntity;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final Lazy hideableViews;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public GoogleOfflineTranslator googleOfflineTranslator;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Server server;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public StringResource stringResource;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public NetworkManager networkManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Lazy wordsCountViewModel;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public NotTranslatableRepository notTranslatableRepository;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public TextTranslationRepository textTranslationRepository;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public OfflineTranslationRepository offlineTranslationRepository;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public CoroutineScope applicationScope;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public WorkManager workManager;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public EpubReaderUIState.Factory epubReaderFactory;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public TxtReaderUIState.Factory txtReaderFactory;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/offline/OfflineLoaderDialog$Type;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "offline_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public enum Type {
        Npt,
        Apt,
        Ypt;


        /* JADX INFO: renamed from: g */
        private static final /* synthetic */ EnumEntries f111621g = EnumEntriesKt.m151454a(m104307a());
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$1", m151441f = "OfflineLoaderDialog.kt", m151442l = {194}, m151443m = "invokeSuspend")
    static final class C149921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f111680l;

        C149921(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OfflineLoaderDialog.this.new C149921(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C149921) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f111680l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                WordsCountViewModel wordsCountViewModelM104239V0 = OfflineLoaderDialog.this.m104239V0();
                BookEntity bookEntityM104282y0 = OfflineLoaderDialog.this.m104282y0();
                this.f111680l = 1;
                if (wordsCountViewModelM104239V0.m111205l(bookEntityM104282y0, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    public OfflineLoaderDialog() {
        super(R.layout.f111755a);
        final Function0 function0 = null;
        this.wordsCountViewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(WordsCountViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                if (function1 != null && (creationExtras = (CreationExtras) function1.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.binding = FragmentViewBindings.m42712e(this, new Function1<OfflineLoaderDialog, DialogOfflineLoaderBinding>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return DialogOfflineLoaderBinding.m104489a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.bookEntity = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.offline.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OfflineLoaderDialog.m104277s0(this.f111961b);
            }
        });
        this.hideableViews = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.offline.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OfflineLoaderDialog.m104240X0(this.f111986b);
            }
        });
    }

    /* JADX INFO: renamed from: G0 */
    private final TextView[] m104238G0() {
        return (TextView[]) this.hideableViews.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public final WordsCountViewModel m104239V0() {
        return (WordsCountViewModel) this.wordsCountViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public static final TextView[] m104240X0(OfflineLoaderDialog offlineLoaderDialog) {
        DialogOfflineLoaderBinding dialogOfflineLoaderBindingM104281x0 = offlineLoaderDialog.m104281x0();
        return new TextView[]{dialogOfflineLoaderBindingM104281x0.f111927o, dialogOfflineLoaderBindingM104281x0.f111916d, dialogOfflineLoaderBindingM104281x0.f111919g, dialogOfflineLoaderBindingM104281x0.f111918f, dialogOfflineLoaderBindingM104281x0.f111924l, dialogOfflineLoaderBindingM104281x0.f111920h, dialogOfflineLoaderBindingM104281x0.f111921i};
    }

    /* JADX INFO: renamed from: Y0 */
    private final void m104241Y0() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        ActivityExtensionsKt.m108695b(fragmentActivityRequireActivity, new OfflineLoaderDialog$initButton$1(this, null), new Function1() { // from class: com.kursx.smartbook.offline.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfflineLoaderDialog.m104243Z0(this.f111972b, (Result) obj);
            }
        }, false);
        m104281x0().f111922j.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.offline.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OfflineLoaderDialog.m104245a1(this.f111974b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public static final Unit m104243Z0(OfflineLoaderDialog offlineLoaderDialog, Result result) {
        Object value = result.getValue();
        if (Result.m150691i(value)) {
            boolean zBooleanValue = ((Boolean) value).booleanValue();
            if (!offlineLoaderDialog.isAdded()) {
                return Unit.f175455a;
            }
            if (zBooleanValue) {
                Button translationLayoutApt = offlineLoaderDialog.m104281x0().f111922j;
                Intrinsics.m151743i(translationLayoutApt, "translationLayoutApt");
                ViewExtensionsKt.m108797r(translationLayoutApt);
                BookEntity bookEntityM104282y0 = offlineLoaderDialog.m104282y0();
                FilesManager filesManagerM104287E0 = offlineLoaderDialog.m104287E0();
                Context contextRequireContext = offlineLoaderDialog.requireContext();
                Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                XmlOfflineTranslator xmlOfflineTranslator = new XmlOfflineTranslator(bookEntityM104282y0, filesManagerM104287E0, contextRequireContext);
                if (xmlOfflineTranslator.getIsUseOffline() && Intrinsics.m151739e(xmlOfflineTranslator.getType(), StringExtensionsKt.m108765d("Apt"))) {
                    offlineLoaderDialog.m104281x0().f111922j.setCompoundDrawablesWithIntrinsicBounds(0, 0, com.kursx.smartbook.res.R.drawable.f114221B, 0);
                }
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:131:0x0367  */
    /* JADX WARN: Code duplicated, block: B:137:0x037a  */
    /* JADX WARN: Code duplicated, block: B:151:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:163:0x0413  */
    /* JADX WARN: Code duplicated, block: B:41:0x014a  */
    /* JADX WARN: Code duplicated, block: B:47:0x015d  */
    /* JADX WARN: Code duplicated, block: B:61:0x01af  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:81:0x0217  */
    /* JADX WARN: Code duplicated, block: B:95:0x027f  */
    /* JADX INFO: renamed from: a1 */
    public static final void m104245a1(final OfflineLoaderDialog offlineLoaderDialog, View view) {
        boolean z2;
        boolean zAfter;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String subscriptionEnd;
        String email;
        boolean zAfter2;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        String subscriptionEnd2;
        String email2;
        if (offlineLoaderDialog.m104293L0().m104950k(SBKey.SETTINGS_DISABLE_FB2_DIVIDING.f112683c.m104992b(offlineLoaderDialog.m104282y0().getFilename()), false)) {
            Context contextRequireContext = offlineLoaderDialog.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            ContextExtensionsKt.m101034f(contextRequireContext, "Disable '" + offlineLoaderDialog.getString(com.kursx.smartbook.shared.R.string.f117671X4) + "' in " + offlineLoaderDialog.getString(com.kursx.smartbook.shared.R.string.f117640U0) + " ", 0, 2, null);
            return;
        }
        PurchasesChecker purchasesCheckerM104304d = offlineLoaderDialog.m104304d();
        final Product product = Product.OFFLINE;
        String str = "email";
        boolean z12 = true;
        if (!purchasesCheckerM104304d.getRegionManager().m108431m()) {
            final EncrDataImpl secretPrefs = purchasesCheckerM104304d.getSecretPrefs();
            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$hasAccess$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM104304d)).booleanValue() && !((Boolean) purchasesCheckerM104304d.getSecretPrefs().m108259n(product).invoke(purchasesCheckerM104304d)).booleanValue()) {
                final Profile profile = purchasesCheckerM104304d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$hasAccess$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        String purchases;
                        List listO0;
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        UserDto userDto = (UserDto) profile.getUser().getValue();
                        return Boolean.valueOf((userDto == null || (purchases = userDto.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product.mo108386d()));
                    }
                }.invoke(purchasesCheckerM104304d)).booleanValue()) {
                    PurchasesChecker purchasesCheckerM104304d2 = offlineLoaderDialog.m104304d();
                    Profile profile2 = purchasesCheckerM104304d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    UserDto userDto = (UserDto) profile2.getUser().getValue();
                    if (userDto == null || (subscriptionEnd2 = userDto.getSubscriptionEnd()) == null) {
                        zAfter2 = false;
                    } else {
                        try {
                            zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                        } catch (NumberFormatException e3) {
                            UserDto userDto2 = (UserDto) profile2.getUser().getValue();
                            if (userDto2 == null || (email2 = userDto2.getEmail()) == null) {
                                email2 = "email";
                            }
                            LoggerKt.m108355b(e3, email2);
                            zAfter2 = false;
                        }
                    }
                    if (zAfter2) {
                        z7 = true;
                    } else {
                        final Product product2 = Product.SUBSCRIPTION;
                        final EncrDataImpl secretPrefs2 = purchasesCheckerM104304d2.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$1
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM104304d2)).booleanValue()) {
                            z7 = true;
                        } else {
                            final Product product3 = Product.HALF_YEAR_SUBSCRIPTION;
                            final EncrDataImpl secretPrefs3 = purchasesCheckerM104304d2.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$2
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                z7 = true;
                            } else {
                                final Product product4 = Product.YEAR_SUBSCRIPTION;
                                final EncrDataImpl secretPrefs4 = purchasesCheckerM104304d2.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$3
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                    z7 = true;
                                } else {
                                    final Product product5 = Product.YEAR_SUBSCRIPTION_1;
                                    final EncrDataImpl secretPrefs5 = purchasesCheckerM104304d2.getSecretPrefs();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$4
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product5.mo108387e(), false));
                                        }
                                    }.invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                }
                            }
                        }
                    }
                    if (z7) {
                        z8 = true;
                    } else {
                        final Product product6 = Product.PREMIUM;
                        Product product7 = Product.OFFLINE;
                        if (product6 == product7 && purchasesCheckerM104304d2.getRegionManager().m108431m()) {
                            z10 = true;
                        } else {
                            final EncrDataImpl secretPrefs6 = purchasesCheckerM104304d2.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$5
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product6.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM104304d2)).booleanValue() || ((Boolean) purchasesCheckerM104304d2.getSecretPrefs().m108259n(product6).invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                z10 = true;
                            } else {
                                final Profile profile3 = purchasesCheckerM104304d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$6
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product6.mo108386d()));
                                    }
                                }.invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                            }
                        }
                        if (z10) {
                            z8 = true;
                        } else {
                            final Product product8 = Product.REWORD_PREMIUM;
                            if (product8 == product7 && purchasesCheckerM104304d2.getRegionManager().m108431m()) {
                                z11 = true;
                            } else {
                                final EncrDataImpl secretPrefs7 = purchasesCheckerM104304d2.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$7
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(secretPrefs7.getPreferences().m119168p(product8.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM104304d2)).booleanValue() || ((Boolean) purchasesCheckerM104304d2.getSecretPrefs().m108259n(product8).invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                    z11 = true;
                                } else {
                                    final Profile profile4 = purchasesCheckerM104304d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$8
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            String purchases;
                                            List listO0;
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                                        }
                                    }.invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                }
                            }
                            if (z11) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                        }
                    }
                    if (!z8 && offlineLoaderDialog.m104282y0().getIsPaid()) {
                        PurchasesChecker purchasesCheckerM104304d3 = offlineLoaderDialog.m104304d();
                        final Product product9 = Product.PREMIUM_BOOKS;
                        Product product10 = Product.OFFLINE;
                        if (product9 == product10 && purchasesCheckerM104304d3.getRegionManager().m108431m()) {
                            z9 = true;
                        } else {
                            final EncrDataImpl secretPrefs8 = purchasesCheckerM104304d3.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$hasAccess$3
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(secretPrefs8.getPreferences().m119168p(product9.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM104304d3)).booleanValue() || ((Boolean) purchasesCheckerM104304d3.getSecretPrefs().m108259n(product9).invoke(purchasesCheckerM104304d3)).booleanValue()) {
                                z9 = true;
                            } else {
                                final Profile profile5 = purchasesCheckerM104304d3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$hasAccess$4
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        UserDto userDto3 = (UserDto) profile5.getUser().getValue();
                                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product9.mo108386d()));
                                    }
                                }.invoke(purchasesCheckerM104304d3)).booleanValue()) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                            }
                        }
                        if (!z9) {
                            Router.DefaultImpls.m108934c(offlineLoaderDialog.m104295N0(), new DestinationActivity.Store(product10), null, false, false, null, 30, null);
                            return;
                        }
                    }
                }
            }
        }
        PurchasesChecker purchasesCheckerM104304d4 = offlineLoaderDialog.m104304d();
        final Product product11 = Product.OFFLINE;
        if (purchasesCheckerM104304d4.getRegionManager().m108431m()) {
            z2 = true;
        } else {
            final EncrDataImpl secretPrefs9 = purchasesCheckerM104304d4.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$hasAccess$5
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(secretPrefs9.getPreferences().m119168p(product11.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM104304d4)).booleanValue() || ((Boolean) purchasesCheckerM104304d4.getSecretPrefs().m108259n(product11).invoke(purchasesCheckerM104304d4)).booleanValue()) {
                z2 = true;
            } else {
                final Profile profile6 = purchasesCheckerM104304d4.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$hasAccess$6
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        String purchases;
                        List listO0;
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        UserDto userDto3 = (UserDto) profile6.getUser().getValue();
                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product11.mo108386d()));
                    }
                }.invoke(purchasesCheckerM104304d4)).booleanValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
        }
        if (!z2) {
            PurchasesChecker purchasesCheckerM104304d5 = offlineLoaderDialog.m104304d();
            Profile profile7 = purchasesCheckerM104304d5.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto3 = (UserDto) profile7.getUser().getValue();
            if (userDto3 == null || (subscriptionEnd = userDto3.getSubscriptionEnd()) == null) {
                zAfter = false;
            } else {
                try {
                    zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                } catch (NumberFormatException e4) {
                    UserDto userDto4 = (UserDto) profile7.getUser().getValue();
                    if (userDto4 != null && (email = userDto4.getEmail()) != null) {
                        str = email;
                    }
                    LoggerKt.m108355b(e4, str);
                    zAfter = false;
                }
            }
            if (zAfter) {
                z3 = true;
            } else {
                final Product product12 = Product.SUBSCRIPTION;
                final EncrDataImpl secretPrefs10 = purchasesCheckerM104304d5.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$9
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(secretPrefs10.getPreferences().m119168p(product12.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM104304d5)).booleanValue()) {
                    z3 = true;
                } else {
                    final Product product13 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl secretPrefs11 = purchasesCheckerM104304d5.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$10
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(secretPrefs11.getPreferences().m119168p(product13.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM104304d5)).booleanValue()) {
                        z3 = true;
                    } else {
                        final Product product14 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl secretPrefs12 = purchasesCheckerM104304d5.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$11
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs12.getPreferences().m119168p(product14.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM104304d5)).booleanValue()) {
                            z3 = true;
                        } else {
                            final Product product15 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl secretPrefs13 = purchasesCheckerM104304d5.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$12
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(secretPrefs13.getPreferences().m119168p(product15.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM104304d5)).booleanValue()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                }
            }
            if (z3) {
                z4 = true;
            } else {
                final Product product16 = Product.PREMIUM;
                Product product17 = Product.OFFLINE;
                if (product16 == product17 && purchasesCheckerM104304d5.getRegionManager().m108431m()) {
                    z5 = true;
                } else {
                    final EncrDataImpl secretPrefs14 = purchasesCheckerM104304d5.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$13
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(secretPrefs14.getPreferences().m119168p(product16.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM104304d5)).booleanValue() || ((Boolean) purchasesCheckerM104304d5.getSecretPrefs().m108259n(product16).invoke(purchasesCheckerM104304d5)).booleanValue()) {
                        z5 = true;
                    } else {
                        final Profile profile8 = purchasesCheckerM104304d5.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$14
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                UserDto userDto5 = (UserDto) profile8.getUser().getValue();
                                return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product16.mo108386d()));
                            }
                        }.invoke(purchasesCheckerM104304d5)).booleanValue()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                }
                if (z5) {
                    z4 = true;
                } else {
                    final Product product18 = Product.REWORD_PREMIUM;
                    if (product18 == product17 && purchasesCheckerM104304d5.getRegionManager().m108431m()) {
                        z6 = true;
                    } else {
                        final EncrDataImpl secretPrefs15 = purchasesCheckerM104304d5.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$15
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs15.getPreferences().m119168p(product18.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM104304d5)).booleanValue() || ((Boolean) purchasesCheckerM104304d5.getSecretPrefs().m108259n(product18).invoke(purchasesCheckerM104304d5)).booleanValue()) {
                            z6 = true;
                        } else {
                            final Profile profile9 = purchasesCheckerM104304d5.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$isPremium$16
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    UserDto userDto5 = (UserDto) profile9.getUser().getValue();
                                    return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product18.mo108386d()));
                                }
                            }.invoke(purchasesCheckerM104304d5)).booleanValue()) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                        }
                    }
                    if (z6) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            if (!z4) {
                PurchasesChecker purchasesCheckerM104304d6 = offlineLoaderDialog.m104304d();
                final Product product19 = Product.PREMIUM_BOOKS;
                if (product19 != Product.OFFLINE || !purchasesCheckerM104304d6.getRegionManager().m108431m()) {
                    final EncrDataImpl secretPrefs16 = purchasesCheckerM104304d6.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$hasAccess$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(secretPrefs16.getPreferences().m119168p(product19.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM104304d6)).booleanValue() && !((Boolean) purchasesCheckerM104304d6.getSecretPrefs().m108259n(product19).invoke(purchasesCheckerM104304d6)).booleanValue()) {
                        final Profile profile10 = purchasesCheckerM104304d6.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$lambda$26$$inlined$hasAccess$8
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                UserDto userDto5 = (UserDto) profile10.getUser().getValue();
                                return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product19.mo108386d()));
                            }
                        }.invoke(purchasesCheckerM104304d6)).booleanValue()) {
                            z12 = false;
                        }
                    }
                }
                if (!z12) {
                    FragmentActivity fragmentActivityRequireActivity = offlineLoaderDialog.requireActivity();
                    Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
                    ActivityExtensionsKt.m108695b(fragmentActivityRequireActivity, new OfflineLoaderDialog$initButton$3$1(offlineLoaderDialog, null), new Function1() { // from class: com.kursx.smartbook.offline.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OfflineLoaderDialog.m104247b1(this.f111980b, (Result) obj);
                        }
                    }, false);
                    return;
                }
            }
        }
        offlineLoaderDialog.m104279u0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public static final Unit m104247b1(OfflineLoaderDialog offlineLoaderDialog, Result result) {
        Object value = result.getValue();
        if (Result.m150691i(value)) {
            BookEntity bookEntity = (BookEntity) value;
            if (bookEntity != null && bookEntity.getIsPaid()) {
                Router.DefaultImpls.m108934c(offlineLoaderDialog.m104295N0(), new DestinationActivity.Store(Product.OFFLINE), null, false, false, null, 30, null);
                Context contextRequireContext = offlineLoaderDialog.requireContext();
                Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                ContextExtensionsKt.m101033e(contextRequireContext, com.kursx.smartbook.shared.R.string.f117626S4, 0, 2, null);
                return Unit.f175455a;
            }
            offlineLoaderDialog.m104279u0();
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c1 */
    private final void m104249c1(Direction direction) {
        Pair[] pairArr = {TuplesKt.m150704a(WordTranslator.YandexWord, m104281x0().f111927o), TuplesKt.m150704a(WordTranslator.Reverso, m104281x0().f111919g), TuplesKt.m150704a(WordTranslator.GoogleWord, m104281x0().f111916d)};
        for (int i3 = 0; i3 < 3; i3++) {
            Pair pair = pairArr[i3];
            WordTranslator wordTranslator = (WordTranslator) pair.getFirst();
            Object second = pair.getSecond();
            Intrinsics.m151743i(second, "component2(...)");
            ((Button) second).setVisibility(ExtensionsKt.m106055b(wordTranslator).mo106362a(direction) ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: d1 */
    private final boolean m104251d1(BookEntity bookEntity) {
        return (bookEntity.m101674G() || bookEntity.m101675H() || bookEntity.m101703f().m108833g() <= 5000000) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
    /* JADX INFO: renamed from: e1 */
    public static final void m104253e1(OfflineLoaderDialog offlineLoaderDialog, Direction direction, Translator translator, Function1 function1, View view) {
        boolean zAfter;
        boolean z2;
        String subscriptionEnd;
        String email;
        PurchasesChecker purchasesCheckerM104304d = offlineLoaderDialog.m104304d();
        Profile profile = purchasesCheckerM104304d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                    email = "email";
                }
                LoggerKt.m108355b(e3, email);
                zAfter = false;
            }
        }
        if (zAfter) {
            z2 = true;
        } else {
            final Product product = Product.SUBSCRIPTION;
            final EncrDataImpl secretPrefs = purchasesCheckerM104304d.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$12$$inlined$isSubscribed$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM104304d)).booleanValue()) {
                z2 = true;
            } else {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl secretPrefs2 = purchasesCheckerM104304d.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$12$$inlined$isSubscribed$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM104304d)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl secretPrefs3 = purchasesCheckerM104304d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$12$$inlined$isSubscribed$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM104304d)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl secretPrefs4 = purchasesCheckerM104304d.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$12$$inlined$isSubscribed$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM104304d)).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (!z2) {
            Router.DefaultImpls.m108934c(offlineLoaderDialog.m104295N0(), new DestinationActivity.Store("OFFLINE_PARAGRAPHS"), null, false, false, null, 30, null);
            return;
        }
        offlineLoaderDialog.m104305w0().mo101014a("OFFLINE_PARAGRAPHS", TuplesKt.m150704a("name_direction", offlineLoaderDialog.m104282y0().m101713r() + "_" + direction.getValue()));
        TextTranslationWorker.Companion companion = TextTranslationWorker.INSTANCE;
        companion.m104426i(offlineLoaderDialog.m104285C0());
        companion.m104431n(offlineLoaderDialog.m104302U0());
        companion.m104430m(offlineLoaderDialog.m104297P0());
        companion.m104429l(offlineLoaderDialog.m104296O0());
        companion.m104428k(offlineLoaderDialog.m104292K0());
        companion.m104427j(offlineLoaderDialog.m104286D0());
        ProgressBar translationLayoutCircleProgress = offlineLoaderDialog.m104281x0().f111923k;
        Intrinsics.m151743i(translationLayoutCircleProgress, "translationLayoutCircleProgress");
        ViewExtensionsKt.m108797r(translationLayoutCircleProgress);
        for (TextView textView : offlineLoaderDialog.m104238G0()) {
            Intrinsics.m151741g(textView);
            ViewExtensionsKt.m108795p(textView);
        }
        UUID uuidM104418a = TextTranslationWorker.INSTANCE.m104418a();
        OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(TextTranslationWorker.class).m41963j(uuidM104418a)).m41964k(offlineLoaderDialog.m104278t0(direction, offlineLoaderDialog.m104282y0(), translator))).m41957b();
        WorkManager.m41938f(offlineLoaderDialog.requireContext().getApplicationContext()).mo41945g(uuidM104418a).m31380i(offlineLoaderDialog.getViewLifecycleOwner(), new OfflineLoaderDialog$sam$androidx_lifecycle_Observer$0(function1));
        offlineLoaderDialog.m104303W0().m41943d(oneTimeWorkRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public static final Unit m104255f1(final OfflineLoaderDialog offlineLoaderDialog, final Direction direction, View it) {
        Intrinsics.m151744j(it, "it");
        DialogBuilder dialogBuilder = DialogBuilder.f117290a;
        Context contextRequireContext = offlineLoaderDialog.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        MaterialDialog.m43403v(MaterialDialog.m43401q(MaterialDialog.m43405y(dialogBuilder.m108233d(contextRequireContext), null, offlineLoaderDialog.getString(com.kursx.smartbook.shared.R.string.f117714c0) + "?", 1, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117621S), null, null, 6, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117714c0), null, new Function1() { // from class: com.kursx.smartbook.offline.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfflineLoaderDialog.m104257g1(this.f111965b, direction, (MaterialDialog) obj);
            }
        }, 2, null).show();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public static final Unit m104257g1(OfflineLoaderDialog offlineLoaderDialog, Direction direction, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        LifecycleOwner viewLifecycleOwner = offlineLoaderDialog.getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), Dispatchers.m158454b(), null, new OfflineLoaderDialog$onViewCreated$3$1$1(offlineLoaderDialog, direction, null), 2, null);
        offlineLoaderDialog.m104281x0().f111921i.setText("");
        TextView translationCounts = offlineLoaderDialog.m104281x0().f111921i;
        Intrinsics.m151743i(translationCounts, "translationCounts");
        ViewExtensionsKt.m108795p(translationCounts);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:44:0x0110  */
    /* JADX WARN: Code duplicated, block: B:58:0x0162  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:92:0x0232  */
    /* JADX WARN: Code duplicated, block: B:94:0x023c  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b7  */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x02b7, please report this as an issue */
    /* JADX INFO: renamed from: h1 */
    public static final Unit m104259h1(OfflineLoaderDialog offlineLoaderDialog, Direction direction, Function1 function1, Translator translator) {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String subscriptionEnd;
        String email;
        Intrinsics.m151744j(translator, "translator");
        PurchasesChecker purchasesCheckerM104304d = offlineLoaderDialog.m104304d();
        final Product product = Product.OFFLINE;
        if (!purchasesCheckerM104304d.getRegionManager().m108431m()) {
            final EncrDataImpl secretPrefs = purchasesCheckerM104304d.getSecretPrefs();
            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$15$$inlined$hasAccess$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM104304d)).booleanValue() && !((Boolean) purchasesCheckerM104304d.getSecretPrefs().m108259n(product).invoke(purchasesCheckerM104304d)).booleanValue()) {
                final Profile profile = purchasesCheckerM104304d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$15$$inlined$hasAccess$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        String purchases;
                        List listO0;
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        UserDto userDto = (UserDto) profile.getUser().getValue();
                        return Boolean.valueOf((userDto == null || (purchases = userDto.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product.mo108386d()));
                    }
                }.invoke(purchasesCheckerM104304d)).booleanValue()) {
                    PurchasesChecker purchasesCheckerM104304d2 = offlineLoaderDialog.m104304d();
                    Profile profile2 = purchasesCheckerM104304d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    UserDto userDto = (UserDto) profile2.getUser().getValue();
                    if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                        zAfter = false;
                    } else {
                        try {
                            zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                        } catch (NumberFormatException e3) {
                            UserDto userDto2 = (UserDto) profile2.getUser().getValue();
                            if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                                email = "email";
                            }
                            LoggerKt.m108355b(e3, email);
                            zAfter = false;
                        }
                    }
                    boolean z6 = true;
                    if (zAfter) {
                        z2 = true;
                    } else {
                        final Product product2 = Product.SUBSCRIPTION;
                        final EncrDataImpl secretPrefs2 = purchasesCheckerM104304d2.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$15$$inlined$isPremium$1
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM104304d2)).booleanValue()) {
                            z2 = true;
                        } else {
                            final Product product3 = Product.HALF_YEAR_SUBSCRIPTION;
                            final EncrDataImpl secretPrefs3 = purchasesCheckerM104304d2.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$15$$inlined$isPremium$2
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                z2 = true;
                            } else {
                                final Product product4 = Product.YEAR_SUBSCRIPTION;
                                final EncrDataImpl secretPrefs4 = purchasesCheckerM104304d2.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$15$$inlined$isPremium$3
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                    z2 = true;
                                } else {
                                    final Product product5 = Product.YEAR_SUBSCRIPTION_1;
                                    final EncrDataImpl secretPrefs5 = purchasesCheckerM104304d2.getSecretPrefs();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$15$$inlined$isPremium$4
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product5.mo108387e(), false));
                                        }
                                    }.invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                }
                            }
                        }
                    }
                    if (z2) {
                        z3 = true;
                    } else {
                        final Product product6 = Product.PREMIUM;
                        Product product7 = Product.OFFLINE;
                        if (product6 == product7 && purchasesCheckerM104304d2.getRegionManager().m108431m()) {
                            z4 = true;
                        } else {
                            final EncrDataImpl secretPrefs6 = purchasesCheckerM104304d2.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$15$$inlined$isPremium$5
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product6.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM104304d2)).booleanValue() || ((Boolean) purchasesCheckerM104304d2.getSecretPrefs().m108259n(product6).invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                z4 = true;
                            } else {
                                final Profile profile3 = purchasesCheckerM104304d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$15$$inlined$isPremium$6
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product6.mo108386d()));
                                    }
                                }.invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            }
                        }
                        if (z4) {
                            z3 = true;
                        } else {
                            final Product product8 = Product.REWORD_PREMIUM;
                            if (product8 == product7 && purchasesCheckerM104304d2.getRegionManager().m108431m()) {
                                z5 = true;
                            } else {
                                final EncrDataImpl secretPrefs7 = purchasesCheckerM104304d2.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$15$$inlined$isPremium$7
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(secretPrefs7.getPreferences().m119168p(product8.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM104304d2)).booleanValue() || ((Boolean) purchasesCheckerM104304d2.getSecretPrefs().m108259n(product8).invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                    z5 = true;
                                } else {
                                    final Profile profile4 = purchasesCheckerM104304d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$15$$inlined$isPremium$8
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            String purchases;
                                            List listO0;
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                                        }
                                    }.invoke(purchasesCheckerM104304d2)).booleanValue()) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                }
                            }
                            if (z5) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                    if (!z3 && !offlineLoaderDialog.m104282y0().m101670C()) {
                        if (offlineLoaderDialog.m104282y0().getIsPaid()) {
                            PurchasesChecker purchasesCheckerM104304d3 = offlineLoaderDialog.m104304d();
                            final Product product9 = Product.PREMIUM_BOOKS;
                            if (product9 != Product.OFFLINE || !purchasesCheckerM104304d3.getRegionManager().m108431m()) {
                                final EncrDataImpl secretPrefs8 = purchasesCheckerM104304d3.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$15$$inlined$hasAccess$3
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(secretPrefs8.getPreferences().m119168p(product9.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM104304d3)).booleanValue() && !((Boolean) purchasesCheckerM104304d3.getSecretPrefs().m108259n(product9).invoke(purchasesCheckerM104304d3)).booleanValue()) {
                                    final Profile profile5 = purchasesCheckerM104304d3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.offline.OfflineLoaderDialog$onViewCreated$lambda$15$$inlined$hasAccess$4
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            String purchases;
                                            List listO0;
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            UserDto userDto3 = (UserDto) profile5.getUser().getValue();
                                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product9.mo108386d()));
                                        }
                                    }.invoke(purchasesCheckerM104304d3)).booleanValue()) {
                                        z6 = false;
                                    }
                                }
                            }
                            if (z6) {
                                if (offlineLoaderDialog.m104251d1(offlineLoaderDialog.m104282y0())) {
                                    DialogBuilder dialogBuilder = DialogBuilder.f117290a;
                                    Context contextRequireContext = offlineLoaderDialog.requireContext();
                                    Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                                    dialogBuilder.m108238l(contextRequireContext, "The book is too big. Write on " + offlineLoaderDialog.m104294M0().mo101051a("mail") + " for downloading offline translation of words");
                                } else {
                                    offlineLoaderDialog.m104281x0().f111926n.setText("0%");
                                    ProgressBar translationLayoutCircleProgress = offlineLoaderDialog.m104281x0().f111923k;
                                    Intrinsics.m151743i(translationLayoutCircleProgress, "translationLayoutCircleProgress");
                                    ViewExtensionsKt.m108797r(translationLayoutCircleProgress);
                                    ProgressBar translationLayoutProgress = offlineLoaderDialog.m104281x0().f111925m;
                                    Intrinsics.m151743i(translationLayoutProgress, "translationLayoutProgress");
                                    ViewExtensionsKt.m108797r(translationLayoutProgress);
                                    offlineLoaderDialog.m104281x0().f111925m.setProgress(0);
                                    UUID uuidM104484a = WordTranslationWorker.INSTANCE.m104484a();
                                    offlineLoaderDialog.m104303W0().m41943d((OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(WordTranslationWorker.class).m41963j(uuidM104484a)).m41964k(offlineLoaderDialog.m104278t0(direction, offlineLoaderDialog.m104282y0(), translator))).m41957b());
                                    WorkManager.m41938f(offlineLoaderDialog.requireContext().getApplicationContext()).mo41945g(uuidM104484a).m31380i(offlineLoaderDialog.getViewLifecycleOwner(), new OfflineLoaderDialog$sam$androidx_lifecycle_Observer$0(function1));
                                }
                            }
                        }
                        offlineLoaderDialog.dismiss();
                        Router.DefaultImpls.m108934c(offlineLoaderDialog.m104295N0(), new DestinationActivity.Store(Product.OFFLINE), null, false, false, null, 30, null);
                    } else if (offlineLoaderDialog.m104251d1(offlineLoaderDialog.m104282y0())) {
                        offlineLoaderDialog.m104281x0().f111926n.setText("0%");
                        ProgressBar translationLayoutCircleProgress2 = offlineLoaderDialog.m104281x0().f111923k;
                        Intrinsics.m151743i(translationLayoutCircleProgress2, "translationLayoutCircleProgress");
                        ViewExtensionsKt.m108797r(translationLayoutCircleProgress2);
                        ProgressBar translationLayoutProgress2 = offlineLoaderDialog.m104281x0().f111925m;
                        Intrinsics.m151743i(translationLayoutProgress2, "translationLayoutProgress");
                        ViewExtensionsKt.m108797r(translationLayoutProgress2);
                        offlineLoaderDialog.m104281x0().f111925m.setProgress(0);
                        UUID uuidM104484a2 = WordTranslationWorker.INSTANCE.m104484a();
                        offlineLoaderDialog.m104303W0().m41943d((OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(WordTranslationWorker.class).m41963j(uuidM104484a2)).m41964k(offlineLoaderDialog.m104278t0(direction, offlineLoaderDialog.m104282y0(), translator))).m41957b());
                        WorkManager.m41938f(offlineLoaderDialog.requireContext().getApplicationContext()).mo41945g(uuidM104484a2).m31380i(offlineLoaderDialog.getViewLifecycleOwner(), new OfflineLoaderDialog$sam$androidx_lifecycle_Observer$0(function1));
                    } else {
                        DialogBuilder dialogBuilder2 = DialogBuilder.f117290a;
                        Context contextRequireContext2 = offlineLoaderDialog.requireContext();
                        Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
                        dialogBuilder2.m108238l(contextRequireContext2, "The book is too big. Write on " + offlineLoaderDialog.m104294M0().mo101051a("mail") + " for downloading offline translation of words");
                    }
                } else if (offlineLoaderDialog.m104251d1(offlineLoaderDialog.m104282y0())) {
                    offlineLoaderDialog.m104281x0().f111926n.setText("0%");
                    ProgressBar translationLayoutCircleProgress3 = offlineLoaderDialog.m104281x0().f111923k;
                    Intrinsics.m151743i(translationLayoutCircleProgress3, "translationLayoutCircleProgress");
                    ViewExtensionsKt.m108797r(translationLayoutCircleProgress3);
                    ProgressBar translationLayoutProgress3 = offlineLoaderDialog.m104281x0().f111925m;
                    Intrinsics.m151743i(translationLayoutProgress3, "translationLayoutProgress");
                    ViewExtensionsKt.m108797r(translationLayoutProgress3);
                    offlineLoaderDialog.m104281x0().f111925m.setProgress(0);
                    UUID uuidM104484a3 = WordTranslationWorker.INSTANCE.m104484a();
                    offlineLoaderDialog.m104303W0().m41943d((OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(WordTranslationWorker.class).m41963j(uuidM104484a3)).m41964k(offlineLoaderDialog.m104278t0(direction, offlineLoaderDialog.m104282y0(), translator))).m41957b());
                    WorkManager.m41938f(offlineLoaderDialog.requireContext().getApplicationContext()).mo41945g(uuidM104484a3).m31380i(offlineLoaderDialog.getViewLifecycleOwner(), new OfflineLoaderDialog$sam$androidx_lifecycle_Observer$0(function1));
                } else {
                    DialogBuilder dialogBuilder3 = DialogBuilder.f117290a;
                    Context contextRequireContext3 = offlineLoaderDialog.requireContext();
                    Intrinsics.m151743i(contextRequireContext3, "requireContext(...)");
                    dialogBuilder3.m108238l(contextRequireContext3, "The book is too big. Write on " + offlineLoaderDialog.m104294M0().mo101051a("mail") + " for downloading offline translation of words");
                }
            } else if (offlineLoaderDialog.m104251d1(offlineLoaderDialog.m104282y0())) {
                offlineLoaderDialog.m104281x0().f111926n.setText("0%");
                ProgressBar translationLayoutCircleProgress4 = offlineLoaderDialog.m104281x0().f111923k;
                Intrinsics.m151743i(translationLayoutCircleProgress4, "translationLayoutCircleProgress");
                ViewExtensionsKt.m108797r(translationLayoutCircleProgress4);
                ProgressBar translationLayoutProgress4 = offlineLoaderDialog.m104281x0().f111925m;
                Intrinsics.m151743i(translationLayoutProgress4, "translationLayoutProgress");
                ViewExtensionsKt.m108797r(translationLayoutProgress4);
                offlineLoaderDialog.m104281x0().f111925m.setProgress(0);
                UUID uuidM104484a4 = WordTranslationWorker.INSTANCE.m104484a();
                offlineLoaderDialog.m104303W0().m41943d((OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(WordTranslationWorker.class).m41963j(uuidM104484a4)).m41964k(offlineLoaderDialog.m104278t0(direction, offlineLoaderDialog.m104282y0(), translator))).m41957b());
                WorkManager.m41938f(offlineLoaderDialog.requireContext().getApplicationContext()).mo41945g(uuidM104484a4).m31380i(offlineLoaderDialog.getViewLifecycleOwner(), new OfflineLoaderDialog$sam$androidx_lifecycle_Observer$0(function1));
            } else {
                DialogBuilder dialogBuilder4 = DialogBuilder.f117290a;
                Context contextRequireContext4 = offlineLoaderDialog.requireContext();
                Intrinsics.m151743i(contextRequireContext4, "requireContext(...)");
                dialogBuilder4.m108238l(contextRequireContext4, "The book is too big. Write on " + offlineLoaderDialog.m104294M0().mo101051a("mail") + " for downloading offline translation of words");
            }
        } else if (offlineLoaderDialog.m104251d1(offlineLoaderDialog.m104282y0())) {
            offlineLoaderDialog.m104281x0().f111926n.setText("0%");
            ProgressBar translationLayoutCircleProgress5 = offlineLoaderDialog.m104281x0().f111923k;
            Intrinsics.m151743i(translationLayoutCircleProgress5, "translationLayoutCircleProgress");
            ViewExtensionsKt.m108797r(translationLayoutCircleProgress5);
            ProgressBar translationLayoutProgress5 = offlineLoaderDialog.m104281x0().f111925m;
            Intrinsics.m151743i(translationLayoutProgress5, "translationLayoutProgress");
            ViewExtensionsKt.m108797r(translationLayoutProgress5);
            offlineLoaderDialog.m104281x0().f111925m.setProgress(0);
            UUID uuidM104484a5 = WordTranslationWorker.INSTANCE.m104484a();
            offlineLoaderDialog.m104303W0().m41943d((OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(WordTranslationWorker.class).m41963j(uuidM104484a5)).m41964k(offlineLoaderDialog.m104278t0(direction, offlineLoaderDialog.m104282y0(), translator))).m41957b());
            WorkManager.m41938f(offlineLoaderDialog.requireContext().getApplicationContext()).mo41945g(uuidM104484a5).m31380i(offlineLoaderDialog.getViewLifecycleOwner(), new OfflineLoaderDialog$sam$androidx_lifecycle_Observer$0(function1));
        } else {
            DialogBuilder dialogBuilder5 = DialogBuilder.f117290a;
            Context contextRequireContext5 = offlineLoaderDialog.requireContext();
            Intrinsics.m151743i(contextRequireContext5, "requireContext(...)");
            dialogBuilder5.m108238l(contextRequireContext5, "The book is too big. Write on " + offlineLoaderDialog.m104294M0().mo101051a("mail") + " for downloading offline translation of words");
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public static final void m104261i1(Function1 function1, View view) {
        function1.invoke(WordTranslator.YandexWord);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public static final void m104263j1(Function1 function1, View view) {
        function1.invoke(WordTranslator.Reverso);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public static final void m104265k1(Function1 function1, View view) {
        function1.invoke(WordTranslator.GoogleWord);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l1 */
    public static final void m104267l1(OfflineLoaderDialog offlineLoaderDialog, View view) {
        offlineLoaderDialog.m104303W0().mo41941b(TextTranslationWorker.INSTANCE.m104421d());
        offlineLoaderDialog.m104303W0().mo41941b(WordTranslationWorker.INSTANCE.m104485b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public static final Unit m104269m1(OfflineLoaderDialog offlineLoaderDialog, View it) {
        Intrinsics.m151744j(it, "it");
        offlineLoaderDialog.dismiss();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n1 */
    public static final Unit m104271n1(OfflineLoaderDialog offlineLoaderDialog, Direction direction, WorkInfo workInfo) {
        int i3 = 0;
        if (workInfo != null) {
            if (workInfo.getState() == WorkInfo.State.RUNNING) {
                Button cancel = offlineLoaderDialog.m104281x0().f111914b;
                Intrinsics.m151743i(cancel, "cancel");
                ViewExtensionsKt.m108797r(cancel);
                float fM41876i = workInfo.getProgress().m41876i("PROGRESS", 0.0f);
                TextView textView = offlineLoaderDialog.m104281x0().f111926n;
                String str = String.format("%.2f%%", Arrays.copyOf(new Object[]{Float.valueOf(fM41876i)}, 1));
                Intrinsics.m151743i(str, "format(...)");
                textView.setText(str);
                offlineLoaderDialog.m104281x0().f111925m.setProgress((int) fM41876i);
                ProgressBar translationLayoutCircleProgress = offlineLoaderDialog.m104281x0().f111923k;
                Intrinsics.m151743i(translationLayoutCircleProgress, "translationLayoutCircleProgress");
                ViewExtensionsKt.m108797r(translationLayoutCircleProgress);
                TextView translationProgress = offlineLoaderDialog.m104281x0().f111926n;
                Intrinsics.m151743i(translationProgress, "translationProgress");
                ViewExtensionsKt.m108797r(translationProgress);
                ProgressBar translationLayoutProgress = offlineLoaderDialog.m104281x0().f111925m;
                Intrinsics.m151743i(translationLayoutProgress, "translationLayoutProgress");
                ViewExtensionsKt.m108797r(translationLayoutProgress);
                TextView[] textViewArrM104238G0 = offlineLoaderDialog.m104238G0();
                int length = textViewArrM104238G0.length;
                while (i3 < length) {
                    TextView textView2 = textViewArrM104238G0[i3];
                    Intrinsics.m151741g(textView2);
                    ViewExtensionsKt.m108795p(textView2);
                    i3++;
                }
                return Unit.f175455a;
            }
            String strM41878k = workInfo.getOutputData().m41878k("e");
            if (strM41878k != null) {
                DialogBuilder dialogBuilder = DialogBuilder.f117290a;
                Context context = offlineLoaderDialog.m104281x0().f111925m.getContext();
                Intrinsics.m151743i(context, "getContext(...)");
                dialogBuilder.m108238l(context, strM41878k);
            }
        }
        ProgressBar translationLayoutCircleProgress2 = offlineLoaderDialog.m104281x0().f111923k;
        Intrinsics.m151743i(translationLayoutCircleProgress2, "translationLayoutCircleProgress");
        ViewExtensionsKt.m108795p(translationLayoutCircleProgress2);
        TextView translationProgress2 = offlineLoaderDialog.m104281x0().f111926n;
        Intrinsics.m151743i(translationProgress2, "translationProgress");
        ViewExtensionsKt.m108795p(translationProgress2);
        ProgressBar translationLayoutProgress2 = offlineLoaderDialog.m104281x0().f111925m;
        Intrinsics.m151743i(translationLayoutProgress2, "translationLayoutProgress");
        ViewExtensionsKt.m108795p(translationLayoutProgress2);
        TextView[] textViewArrM104238G1 = offlineLoaderDialog.m104238G0();
        int length2 = textViewArrM104238G1.length;
        while (i3 < length2) {
            TextView textView3 = textViewArrM104238G1[i3];
            Intrinsics.m151741g(textView3);
            ViewExtensionsKt.m108797r(textView3);
            i3++;
        }
        offlineLoaderDialog.m104249c1(direction);
        offlineLoaderDialog.m104273o1();
        Button cancel2 = offlineLoaderDialog.m104281x0().f111914b;
        Intrinsics.m151743i(cancel2, "cancel");
        ViewExtensionsKt.m108795p(cancel2);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: o1 */
    private final void m104273o1() {
        KotlinExtensionsKt.m108757l(getViewLifecycleOwner().getLifecycle(), new OfflineLoaderDialog$refreshButtons$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final BookEntity m104277s0(OfflineLoaderDialog offlineLoaderDialog) {
        Bundle bundleRequireArguments = offlineLoaderDialog.requireArguments();
        Intrinsics.m151743i(bundleRequireArguments, "requireArguments(...)");
        BookEntity bookEntityMo101436b = offlineLoaderDialog.m104306z0().getBooksDao().mo101436b(BundleExtensionsKt.m108713b(bundleRequireArguments, "FILE_NAME"));
        Intrinsics.m151741g(bookEntityMo101436b);
        return bookEntityMo101436b;
    }

    /* JADX INFO: renamed from: t0 */
    private final Data m104278t0(Direction direction, BookEntity bookEntity, Translator translator) throws Throwable {
        Data.Builder builder = new Data.Builder();
        builder.m41884e("FILE_NAME", bookEntity.getFilename());
        builder.m41884e("DIRECTION", direction.getValue());
        builder.m41884e("TRANSLATOR", translator.getId());
        Data dataM41880a = builder.m41880a();
        Intrinsics.m151743i(dataM41880a, "build(...)");
        return dataM41880a;
    }

    /* JADX INFO: renamed from: u0 */
    private final void m104279u0() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        ActivityExtensionsKt.m108695b(fragmentActivityRequireActivity, new OfflineLoaderDialog$downloadPt$1(this, null), new Function1() { // from class: com.kursx.smartbook.offline.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfflineLoaderDialog.m104280v0(this.f111984b, (Result) obj);
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final Unit m104280v0(OfflineLoaderDialog offlineLoaderDialog, Result result) {
        Object value = result.getValue();
        if (Result.m150691i(value)) {
            String str = (String) value;
            Context contextRequireContext = offlineLoaderDialog.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            Intrinsics.m151741g(str);
            ContextExtensionsKt.m101034f(contextRequireContext, str, 0, 2, null);
            offlineLoaderDialog.m104281x0().f111922j.setCompoundDrawablesWithIntrinsicBounds(0, 0, com.kursx.smartbook.res.R.drawable.f114221B, 0);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public final DialogOfflineLoaderBinding m104281x0() {
        return (DialogOfflineLoaderBinding) this.binding.getValue(this, f111587K[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0 */
    public final BookEntity m104282y0() {
        return (BookEntity) this.bookEntity.getValue();
    }

    /* JADX INFO: renamed from: A0 */
    public final DirectoriesManager m104283A0() {
        DirectoriesManager directoriesManager = this.directoriesManager;
        if (directoriesManager != null) {
            return directoriesManager;
        }
        Intrinsics.m151734B("directoriesManager");
        return null;
    }

    /* JADX INFO: renamed from: B0 */
    public final EncrDataImpl m104284B0() {
        EncrDataImpl encrDataImpl = this.encrData;
        if (encrDataImpl != null) {
            return encrDataImpl;
        }
        Intrinsics.m151734B("encrData");
        return null;
    }

    /* JADX INFO: renamed from: C0 */
    public final EpubReaderUIState.Factory m104285C0() {
        EpubReaderUIState.Factory factory = this.epubReaderFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("epubReaderFactory");
        return null;
    }

    /* JADX INFO: renamed from: D0 */
    public final Fb2ReaderUIState.Factory m104286D0() {
        Fb2ReaderUIState.Factory factory = this.fb2ReaderFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("fb2ReaderFactory");
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public final FilesManager m104287E0() {
        FilesManager filesManager = this.filesManager;
        if (filesManager != null) {
            return filesManager;
        }
        Intrinsics.m151734B("filesManager");
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public final GoogleOfflineTranslator m104288F0() {
        GoogleOfflineTranslator googleOfflineTranslator = this.googleOfflineTranslator;
        if (googleOfflineTranslator != null) {
            return googleOfflineTranslator;
        }
        Intrinsics.m151734B("googleOfflineTranslator");
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    public final NetworkManager m104289H0() {
        NetworkManager networkManager = this.networkManager;
        if (networkManager != null) {
            return networkManager;
        }
        Intrinsics.m151734B("networkManager");
        return null;
    }

    /* JADX INFO: renamed from: I0 */
    public final NotTranslatableRepository m104290I0() {
        NotTranslatableRepository notTranslatableRepository = this.notTranslatableRepository;
        if (notTranslatableRepository != null) {
            return notTranslatableRepository;
        }
        Intrinsics.m151734B("notTranslatableRepository");
        return null;
    }

    /* JADX INFO: renamed from: J0 */
    public final OfflineTranslationRepository m104291J0() {
        OfflineTranslationRepository offlineTranslationRepository = this.offlineTranslationRepository;
        if (offlineTranslationRepository != null) {
            return offlineTranslationRepository;
        }
        Intrinsics.m151734B("offlineTranslationRepository");
        return null;
    }

    /* JADX INFO: renamed from: K0 */
    public final OldFb2ReaderUIState.Factory m104292K0() {
        OldFb2ReaderUIState.Factory factory = this.oldFb2ReaderFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("oldFb2ReaderFactory");
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public final Preferences m104293L0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    public final FirebaseRemoteConfig m104294M0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: N0 */
    public final Router m104295N0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: O0 */
    public final Sb2ReaderUIState.Factory m104296O0() {
        Sb2ReaderUIState.Factory factory = this.sb2ReaderFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("sb2ReaderFactory");
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public final SbReaderUIState.Factory m104297P0() {
        SbReaderUIState.Factory factory = this.sbReaderFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("sbReaderFactory");
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public final Server m104298Q0() {
        Server server = this.server;
        if (server != null) {
            return server;
        }
        Intrinsics.m151734B(C14330zk.f104882a);
        return null;
    }

    /* JADX INFO: renamed from: R0 */
    public final StringResource m104299R0() {
        StringResource stringResource = this.stringResource;
        if (stringResource != null) {
            return stringResource;
        }
        Intrinsics.m151734B("stringResource");
        return null;
    }

    /* JADX INFO: renamed from: S0 */
    public final TextTranslationRepository m104300S0() {
        TextTranslationRepository textTranslationRepository = this.textTranslationRepository;
        if (textTranslationRepository != null) {
            return textTranslationRepository;
        }
        Intrinsics.m151734B("textTranslationRepository");
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public final TranslatorApiProvider m104301T0() {
        TranslatorApiProvider translatorApiProvider = this.translatorApiProvider;
        if (translatorApiProvider != null) {
            return translatorApiProvider;
        }
        Intrinsics.m151734B("translatorApiProvider");
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public final TxtReaderUIState.Factory m104302U0() {
        TxtReaderUIState.Factory factory = this.txtReaderFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("txtReaderFactory");
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    public final WorkManager m104303W0() {
        WorkManager workManager = this.workManager;
        if (workManager != null) {
            return workManager;
        }
        Intrinsics.m151734B("workManager");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final PurchasesChecker m104304d() {
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        if (purchasesChecker != null) {
            return purchasesChecker;
        }
        Intrinsics.m151734B("purchasesChecker");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00c2  */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        final Translator translator;
        Translator translatorM102627a;
        Intrinsics.m151744j(view, "view");
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new C149921(null), 3, null);
        final Direction direction = new Direction(m104282y0().m101715t(), m104293L0().m104959v());
        m104273o1();
        m104249c1(direction);
        final Function1 function1 = new Function1() { // from class: com.kursx.smartbook.offline.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfflineLoaderDialog.m104271n1(this.f111987b, direction, (WorkInfo) obj);
            }
        };
        WorkManager.m41938f(requireContext().getApplicationContext()).mo41945g(TextTranslationWorker.INSTANCE.m104421d()).m31380i(getViewLifecycleOwner(), new OfflineLoaderDialog$sam$androidx_lifecycle_Observer$0(function1));
        WorkManager.m41938f(requireContext().getApplicationContext()).mo41945g(WordTranslationWorker.INSTANCE.m104485b()).m31380i(getViewLifecycleOwner(), new OfflineLoaderDialog$sam$androidx_lifecycle_Observer$0(function1));
        String strM108249d = m104284B0().m108249d();
        if (strM108249d == null || (translatorM102627a = Translator.INSTANCE.m102627a(strM108249d)) == null) {
            translator = TextTranslator.Text;
        } else {
            if (translatorM102627a == TextTranslator.Text) {
                translatorM102627a = null;
            }
            if (translatorM102627a == null) {
                translator = TextTranslator.Text;
            } else {
                CharSequence charSequence = (CharSequence) AutomaticTextTranslatorKt.m106029a(m104293L0(), translatorM102627a.getId()).m150681e();
                translator = charSequence == null || charSequence.length() == 0 ? null : translatorM102627a;
                if (translator == null) {
                    translator = TextTranslator.Text;
                }
            }
        }
        m104281x0().f111918f.setCompoundDrawablesWithIntrinsicBounds(TranslatorExtensionsKt.m110172a(translator), 0, 0, 0);
        m104281x0().f111918f.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.offline.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OfflineLoaderDialog.m104253e1(this.f111989b, direction, translator, function1, view2);
            }
        });
        ViewExtensionsKt.m108799t(view, R.id.f111751p, new Function1() { // from class: com.kursx.smartbook.offline.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfflineLoaderDialog.m104255f1(this.f111993b, direction, (View) obj);
            }
        });
        final Function1 function2 = new Function1() { // from class: com.kursx.smartbook.offline.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfflineLoaderDialog.m104259h1(this.f111995b, direction, function1, (Translator) obj);
            }
        };
        m104281x0().f111927o.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.offline.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OfflineLoaderDialog.m104261i1(function2, view2);
            }
        });
        m104281x0().f111919g.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.offline.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OfflineLoaderDialog.m104263j1(function2, view2);
            }
        });
        m104281x0().f111916d.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.offline.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OfflineLoaderDialog.m104265k1(function2, view2);
            }
        });
        if (!m104282y0().m101674G() && !m104282y0().m101675H()) {
            m104241Y0();
        }
        m104281x0().f111914b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.offline.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OfflineLoaderDialog.m104267l1(this.f111906b, view2);
            }
        });
        ViewExtensionsKt.m108799t(view, R.id.f111737b, new Function1() { // from class: com.kursx.smartbook.offline.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OfflineLoaderDialog.m104269m1(this.f111963b, (View) obj);
            }
        });
    }

    /* JADX INFO: renamed from: w0 */
    public final AnalyticsImpl m104305w0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: z0 */
    public final DatabaseHelper m104306z0() {
        DatabaseHelper databaseHelper = this.databaseHelper;
        if (databaseHelper != null) {
            return databaseHelper;
        }
        Intrinsics.m151734B("databaseHelper");
        return null;
    }
}
