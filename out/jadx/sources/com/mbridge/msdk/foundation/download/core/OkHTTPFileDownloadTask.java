package com.mbridge.msdk.foundation.download.core;

import android.text.TextUtils;
import com.json.C13293am;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResponse;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.same.C16410d;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.thrid.okhttp.CacheControl;
import com.mbridge.msdk.thrid.okhttp.Call;
import com.mbridge.msdk.thrid.okhttp.OkHttpClient;
import com.mbridge.msdk.thrid.okhttp.Request;
import com.mbridge.msdk.thrid.okhttp.Response;
import com.mbridge.msdk.thrid.okhttp.ResponseBody;
import com.mbridge.msdk.tracker.network.C17161q;
import com.mbridge.msdk.tracker.network.toolbox.OKHTTPEventListener;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
class OkHTTPFileDownloadTask implements IDownloadTask {
    private static final String CLOSE = "close";
    private static final String CONNECTION = "Connection";
    private static final String FORMAT_RANGE = "bytes=%d-";
    private static final String RESPONSE_BODY_IS_NULL = "response body is null";
    private static final String RESPONSE_CODE = "responseCode ";
    private static final String RESPONSE_CONTENT_LENGTH_IS_NULL = "response content length is null";
    private static final String RESPONSE_INPUTSTREAM_IS_NULL = "response inputStream is null";
    private static final String RESPONSE_IS_NULL = "response is null";
    private final IDatabaseHelper _databaseHelper;
    private volatile DownloadMessage _downloadMessage;
    private DownloadModel _downloadModel;
    private final DownloadRequest _downloadRequest;
    private DownloadResponse _downloadResponse;
    private DownloaderReporter.Builder _downloaderReporter;
    private String _etag = "";
    private InputStream _inputStream;
    private DownloadFileOutputStream _outputStream;
    private ResponseBody _responseBody;
    private C17161q monitor;

    private OkHTTPFileDownloadTask(DownloadRequest downloadRequest, DownloadModel downloadModel, IDatabaseHelper iDatabaseHelper, DownloadMessage downloadMessage, DownloaderReporter.Builder builder) {
        this._downloadRequest = downloadRequest;
        this._downloadModel = downloadModel;
        this._databaseHelper = iDatabaseHelper;
        this._downloadMessage = downloadMessage;
        this._downloaderReporter = builder;
    }

    public static IDownloadTask create(DownloadRequest downloadRequest, DownloadModel downloadModel, IDatabaseHelper iDatabaseHelper, DownloadMessage downloadMessage, DownloaderReporter.Builder builder) {
        if (Objects.isNull(builder)) {
            builder = new DownloaderReporter.Builder(DownloadCommon.DOWNLOAD_REPORT_KEY);
        }
        return new OkHTTPFileDownloadTask(downloadRequest, downloadModel, iDatabaseHelper, downloadMessage, builder);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0117  */
    /* JADX WARN: Code duplicated, block: B:33:0x012f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0184  */
    /* JADX WARN: Code duplicated, block: B:47:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:50:0x01b2 A[LOOP:0: B:31:0x0126->B:50:0x01b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:59:0x0221 A[Catch: all -> 0x022b, TryCatch #4 {all -> 0x022b, blocks: (B:57:0x0217, B:59:0x0221, B:61:0x0225, B:64:0x022f, B:68:0x0247, B:67:0x0240), top: B:94:0x0217 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0225 A[Catch: all -> 0x022b, TryCatch #4 {all -> 0x022b, blocks: (B:57:0x0217, B:59:0x0221, B:61:0x0225, B:64:0x022f, B:68:0x0247, B:67:0x0240), top: B:94:0x0217 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0240 A[Catch: all -> 0x022b, TryCatch #4 {all -> 0x022b, blocks: (B:57:0x0217, B:59:0x0221, B:61:0x0225, B:64:0x022f, B:68:0x0247, B:67:0x0240), top: B:94:0x0217 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x026c A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:70:0x0265, B:72:0x026c, B:75:0x0274, B:77:0x027a, B:79:0x0280), top: B:86:0x0265 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:94:0x0217 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ac A[SYNTHETIC] */
    private DownloadResponse handleInputStream(String str, String str2, String str3, String str4) throws IllegalAccessException, IOException {
        String md5;
        MessageDigest messageDigest;
        String str5;
        boolean z2;
        C17161q c17161q;
        byte[] bArr;
        int i3;
        String str6;
        DownloadResponse downloadResponse;
        C17161q c17161q2;
        String str7;
        MessageDigest messageDigest2;
        String str8;
        C17161q c17161q3;
        String strHexEncode;
        String lowerCase;
        C17161q c17161q4;
        DownloadResponse downloadResponse2;
        C17161q c17161q5;
        String str9 = IDownloadTask.TAG;
        DownloadResponse downloadResponse3 = new DownloadResponse();
        if (Objects.isNull(this._downloadModel)) {
            DownloadModel downloadModelCreate = DownloadModel.create(this._downloadRequest.getDownloadId(), this._downloadMessage.getDownloadUrl(), this._downloadMessage.getResourceUrl(), str4, str2, this._downloadMessage.getSaveFileName(), this._downloadRequest.getTotalBytes(), 0L, this._downloadMessage.getDownloadRate(), 1, this._downloadMessage.getDownloadResourceType());
            this._downloadModel = downloadModelCreate;
            this._databaseHelper.insert(downloadModelCreate);
        } else {
            DownloadModel downloadModelCreate2 = DownloadModel.create(this._downloadModel.getDownloadId(), this._downloadModel.getDownloadUrl(), this._downloadMessage.getResourceUrl(), this._downloadModel.getEtag(), this._downloadModel.getSaveDirectorPath(), this._downloadModel.getSaveFileName(), this._downloadRequest.getTotalBytes(), this._downloadModel.getDownloadedBytes(), this._downloadMessage.getDownloadRate(), this._downloadModel.getUsageCounter() + 1, this._downloadMessage.getDownloadResourceType());
            this._downloadModel = downloadModelCreate2;
            this._databaseHelper.update(downloadModelCreate2, str2);
        }
        DownloadFileOutputStream downloadFileOutputStream = MBResourceManager.getInstance().getDownloadFileOutputStream(new File(str2, str));
        this._outputStream = downloadFileOutputStream;
        downloadFileOutputStream.seek(this._downloadRequest.getDownloadedBytes());
        MessageDigest messageDigest3 = null;
        try {
            if (this._downloadMessage != null && this._downloadMessage.isCheckMD5() && !TextUtils.isEmpty(this._downloadMessage.getMd5())) {
                md5 = this._downloadMessage.getMd5();
                try {
                    messageDigest3 = MessageDigest.getInstance(SameMD5.TAG);
                    if (this._downloadMessage.getDownloadRate() == 100 && !TextUtils.isEmpty(md5)) {
                        z2 = true;
                    }
                    messageDigest = messageDigest3;
                    str5 = md5;
                    while (true) {
                        i3 = this._inputStream.read(bArr);
                        if (i3 != -1) {
                            str6 = str9;
                            downloadResponse = downloadResponse3;
                            break;
                        }
                        this._outputStream.write(bArr, 0, i3);
                        DownloadRequest downloadRequest = this._downloadRequest;
                        downloadRequest.setDownloadedBytes(downloadRequest.getDownloadedBytes() + ((long) i3));
                        if (z2 && messageDigest != null) {
                            try {
                                messageDigest.update(bArr, 0, i3);
                            } catch (Exception unused) {
                            }
                        }
                        this._outputStream.flushAndSync();
                        int downloadRate = Utils.getDownloadRate(this._downloadRequest.getTotalBytes(), this._downloadRequest.getDownloadedBytes());
                        str6 = str9;
                        downloadResponse2 = downloadResponse3;
                        sendProgress(this._downloadRequest, this._downloadMessage, this._downloadRequest.getDownloadedBytes(), this._downloadRequest.getTotalBytes(), downloadRate);
                        c17161q5 = this.monitor;
                        if (c17161q5 != null) {
                            c17161q5.m114724f(this._downloadRequest.getDownloadedBytes());
                        }
                        if (this._downloadMessage.getDownloadRate() == 100 && downloadRate >= this._downloadMessage.getDownloadRate()) {
                            downloadResponse = downloadResponse2;
                            break;
                        }
                        if (this._downloadRequest.getStatus() == DownloadStatus.CANCELLED) {
                            downloadResponse = downloadResponse2;
                            downloadResponse.setCancelled(true);
                            break;
                        }
                        str9 = str6;
                        downloadResponse3 = downloadResponse2;
                    }
                } catch (Throwable th) {
                    th = th;
                    GlobalComponent.getInstance().getLogger().log(IDownloadTask.TAG, th.getMessage());
                    messageDigest = messageDigest3;
                    str5 = md5;
                    z2 = false;
                }
                c17161q = this.monitor;
                if (c17161q != null) {
                    c17161q.m114720d("process_data_start");
                }
                bArr = new byte[GlobalComponent.getInstance().getByteBufferSize()];
                c17161q2 = this.monitor;
                if (c17161q2 != null) {
                    c17161q2.m114720d("process_data_end");
                }
                str7 = str5;
                messageDigest2 = messageDigest;
                GlobalComponent.getInstance().getDatabaseHelper().updateProgress(str3, str2, DownloadModel.create(str3, this._downloadMessage.getDownloadUrl(), this._downloadMessage.getResourceUrl(), str4, str2, this._downloadMessage.getSaveFileName(), this._downloadRequest.getTotalBytes(), this._downloadRequest.getDownloadedBytes(), this._downloadMessage.getDownloadRate(), this._downloadModel.getUsageCounter(), this._downloadMessage.getDownloadResourceType()));
                if (z2) {
                    try {
                        if (this._downloadRequest.getStatus() != DownloadStatus.CANCELLED) {
                            c17161q3 = this.monitor;
                            if (c17161q3 != null) {
                                c17161q3.m114720d("validate_data_start");
                            }
                            strHexEncode = SameMD5.hexEncode(messageDigest2.digest());
                            lowerCase = TextUtils.isEmpty(str7) ? "" : str7.toLowerCase(Locale.US);
                            str8 = str6;
                            try {
                                GlobalComponent.getInstance().getLogger().log(str8, strHexEncode + " " + lowerCase);
                                c17161q4 = this.monitor;
                                if (c17161q4 != null) {
                                    c17161q4.m114720d("validate_data_end");
                                }
                                if (!TextUtils.isEmpty(strHexEncode) && !strHexEncode.equals(lowerCase)) {
                                    this._downloadMessage.setMd5VerifyResult(1);
                                    downloadResponse.setFailed(true);
                                    downloadResponse.setError(new DownloadError(new Exception("File MD5 check fail.")));
                                    return downloadResponse;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                GlobalComponent.getInstance().getLogger().log(str8, th.getMessage());
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        str8 = str6;
                    }
                }
                if (!downloadResponse.isCancelled()) {
                    downloadResponse.setSuccessful(true);
                }
                return downloadResponse;
            }
            md5 = "";
            z2 = false;
            messageDigest = messageDigest3;
            str5 = md5;
            while (true) {
                i3 = this._inputStream.read(bArr);
                if (i3 != -1) {
                    str6 = str9;
                    downloadResponse = downloadResponse3;
                    break;
                }
                this._outputStream.write(bArr, 0, i3);
                DownloadRequest downloadRequest2 = this._downloadRequest;
                downloadRequest2.setDownloadedBytes(downloadRequest2.getDownloadedBytes() + ((long) i3));
                if (z2) {
                    messageDigest.update(bArr, 0, i3);
                }
                this._outputStream.flushAndSync();
                int downloadRate2 = Utils.getDownloadRate(this._downloadRequest.getTotalBytes(), this._downloadRequest.getDownloadedBytes());
                str6 = str9;
                downloadResponse2 = downloadResponse3;
                sendProgress(this._downloadRequest, this._downloadMessage, this._downloadRequest.getDownloadedBytes(), this._downloadRequest.getTotalBytes(), downloadRate2);
                c17161q5 = this.monitor;
                if (c17161q5 != null) {
                    c17161q5.m114724f(this._downloadRequest.getDownloadedBytes());
                }
                if (this._downloadMessage.getDownloadRate() == 100) {
                    if (this._downloadRequest.getStatus() == DownloadStatus.CANCELLED) {
                        downloadResponse = downloadResponse2;
                        downloadResponse.setCancelled(true);
                        break;
                    }
                    str9 = str6;
                    downloadResponse3 = downloadResponse2;
                } else {
                    if (this._downloadRequest.getStatus() == DownloadStatus.CANCELLED) {
                        downloadResponse = downloadResponse2;
                        downloadResponse.setCancelled(true);
                        break;
                    }
                    str9 = str6;
                    downloadResponse3 = downloadResponse2;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            md5 = "";
        }
        c17161q = this.monitor;
        if (c17161q != null) {
            c17161q.m114720d("process_data_start");
        }
        bArr = new byte[GlobalComponent.getInstance().getByteBufferSize()];
        c17161q2 = this.monitor;
        if (c17161q2 != null) {
            c17161q2.m114720d("process_data_end");
        }
        str7 = str5;
        messageDigest2 = messageDigest;
        GlobalComponent.getInstance().getDatabaseHelper().updateProgress(str3, str2, DownloadModel.create(str3, this._downloadMessage.getDownloadUrl(), this._downloadMessage.getResourceUrl(), str4, str2, this._downloadMessage.getSaveFileName(), this._downloadRequest.getTotalBytes(), this._downloadRequest.getDownloadedBytes(), this._downloadMessage.getDownloadRate(), this._downloadModel.getUsageCounter(), this._downloadMessage.getDownloadResourceType()));
        if (z2) {
            if (this._downloadRequest.getStatus() != DownloadStatus.CANCELLED) {
                c17161q3 = this.monitor;
                if (c17161q3 != null) {
                    c17161q3.m114720d("validate_data_start");
                }
                strHexEncode = SameMD5.hexEncode(messageDigest2.digest());
                lowerCase = TextUtils.isEmpty(str7) ? "" : str7.toLowerCase(Locale.US);
                str8 = str6;
                GlobalComponent.getInstance().getLogger().log(str8, strHexEncode + " " + lowerCase);
                c17161q4 = this.monitor;
                if (c17161q4 != null) {
                    c17161q4.m114720d("validate_data_end");
                }
                if (!TextUtils.isEmpty(strHexEncode)) {
                    this._downloadMessage.setMd5VerifyResult(1);
                    downloadResponse.setFailed(true);
                    downloadResponse.setError(new DownloadError(new Exception("File MD5 check fail.")));
                    return downloadResponse;
                }
            }
        }
        if (!downloadResponse.isCancelled()) {
            downloadResponse.setSuccessful(true);
        }
        return downloadResponse;
    }

    private void handlerException(String str, String str2, String str3, Exception exc) {
        try {
            if (Objects.isNotNull(this._databaseHelper) && Objects.isNotNull(this._downloadRequest)) {
                if (!C16491ah.m112977a().m112988a("r_f_s_d_e", true)) {
                    this._databaseHelper.remove(str3, str2);
                    MBResourceManager.getInstance().deleteFile(new File(this._downloadRequest.getCacheDirectoryPath() + this._downloadMessage.getSaveFileName()));
                }
                this._downloadRequest.setDownloadedBytes(0L);
                this._downloadRequest.setTotalBytes(0L);
            }
        } catch (Exception e3) {
            GlobalComponent.getInstance().getLogger().log(IDownloadTask.TAG, e3.getMessage());
        }
        this._downloadResponse.setError(exc);
    }

    private DownloadResponse handlerRequestSuccessful(String str, String str2, String str3, Response response, int i3) throws IllegalAccessException, IOException {
        DownloadResponse downloadResponse = new DownloadResponse();
        boolean zIsSupportResume = isSupportResume(i3, this._downloadModel);
        boolean z2 = (response == null || this._downloadRequest == null || i3 != 206 || response.body() == null || this._downloadRequest.getTotalBytes() <= 0 || response.body().contentLength() == this._downloadRequest.getTotalBytes() - this._downloadRequest.getDownloadedBytes()) ? false : true;
        if (!zIsSupportResume && z2) {
            this._downloadRequest.setDownloadedBytes(0L);
            this._downloadRequest.setTotalBytes(0L);
            if (Objects.isNotNull(this._databaseHelper)) {
                this._databaseHelper.remove(str3, str2);
            }
            this._downloadModel = null;
            MBResourceManager.getInstance().deleteFile(new File(this._downloadRequest.getCacheDirectoryPath() + this._downloadMessage.getSaveFileName()));
        }
        ResponseBody responseBodyBody = response.body();
        this._responseBody = responseBodyBody;
        if (Objects.isNull(responseBodyBody)) {
            downloadResponse.setError(new IOException(RESPONSE_BODY_IS_NULL));
            this._downloadRequest.setTotalBytes(0L);
            this._downloadRequest.setDownloadedBytes(0L);
            return downloadResponse;
        }
        long jContentLength = this._responseBody.contentLength();
        if (jContentLength <= 0) {
            downloadResponse.setError(new IOException(RESPONSE_CONTENT_LENGTH_IS_NULL));
            return downloadResponse;
        }
        if (this._downloadRequest.getTotalBytes() == 0) {
            this._downloadRequest.setTotalBytes(jContentLength);
        }
        InputStream inputStreamByteStream = this._responseBody.byteStream();
        this._inputStream = inputStreamByteStream;
        if (!Objects.isNull(inputStreamByteStream)) {
            return handleInputStream(str, str2, str3, this._etag);
        }
        downloadResponse.setError(new IOException(RESPONSE_INPUTSTREAM_IS_NULL));
        return downloadResponse;
    }

    private boolean isSupportResume(int i3, DownloadModel downloadModel) {
        return i3 == 206 && !TextUtils.isEmpty(this._etag) && (downloadModel == null || TextUtils.equals(this._etag, downloadModel.getEtag()));
    }

    private void reportDownloadMessage() {
        boolean zIsSuccessful = this._downloadResponse.isSuccessful();
        this._downloaderReporter.add("su", Boolean.toString(zIsSuccessful));
        boolean zIsCancelled = this._downloadResponse.isCancelled();
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_CANCEL, Boolean.toString(zIsCancelled));
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE, String.valueOf(Utils.getDownloadRate(this._downloadRequest.getTotalBytes(), this._downloadRequest.getDownloadedBytes())));
        if (!zIsSuccessful && !zIsCancelled) {
            this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_REASON, this._downloadResponse.getErrorMessage());
        }
        C17161q c17161q = this.monitor;
        if (c17161q != null) {
            if (zIsSuccessful) {
                c17161q.m114712b(1);
            } else {
                String errorMessage = this._downloadResponse.getErrorMessage();
                DownloadError error = this._downloadResponse.getError();
                Exception exception = error == null ? null : error.getException();
                C17161q c17161q2 = this.monitor;
                if (zIsCancelled) {
                    exception = new IOException("download request canceled");
                }
                c17161q2.m114707a(exception);
                if (TextUtils.equals(errorMessage, "timeout")) {
                    this.monitor.m114712b(3);
                } else {
                    this.monitor.m114712b(2);
                }
            }
        }
        this._downloaderReporter.build().report();
    }

    private void sendProgress(DownloadRequest downloadRequest, DownloadMessage downloadMessage, long j3, long j4, int i3) {
        if (downloadRequest.getStatus() != DownloadStatus.CANCELLED) {
            downloadRequest.handlerProcessEvent(downloadMessage, new DownloadProgress(j3, j4, i3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [com.mbridge.msdk.thrid.okhttp.Response] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // com.mbridge.msdk.foundation.download.core.IDownloadTask
    public DownloadResponse run() throws Throwable {
        OkHTTPFileDownloadTask okHTTPFileDownloadTask;
        this._downloadResponse = new DownloadResponse();
        if (this._downloadRequest.getStatus() == DownloadStatus.CANCELLED) {
            this._downloadResponse.setCancelled(true);
            return this._downloadResponse;
        }
        long totalBytes = this._downloadRequest.getTotalBytes();
        long downloadedBytes = this._downloadRequest.getDownloadedBytes();
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_CURRENT_RATE, String.valueOf(Utils.getDownloadRate(totalBytes, downloadedBytes)));
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_DOWNLOAD_BYTES, String.valueOf(downloadedBytes));
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_TOTAL_BYTES, String.valueOf(totalBytes));
        if (totalBytes != 0 && downloadedBytes != 0 && totalBytes == downloadedBytes) {
            this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR_VALUE);
            this._downloaderReporter.build().report();
            this._downloadResponse.setSuccessful(true);
            return this._downloadResponse;
        }
        String saveFileName = this._downloadMessage.getSaveFileName();
        String cacheDirectoryPath = this._downloadRequest.getCacheDirectoryPath();
        String downloadId = this._downloadRequest.getDownloadId();
        String downloadUrl = this._downloadMessage.getDownloadUrl();
        C17161q monitor = this._downloadRequest.getMonitor();
        this.monitor = monitor;
        if (monitor == null && this._downloadRequest.canTrack() && !TextUtils.isEmpty(downloadUrl)) {
            C17161q c17161q = new C17161q(C16410d.m112538a((DownloadRequest<?>) this._downloadRequest), C13293am.f99294a);
            this.monitor = c17161q;
            c17161q.m114708a(downloadUrl);
            this._downloadRequest.setMonitor(this.monitor);
        }
        long timeout = this._downloadRequest.getTimeout();
        long connectTimeout = this._downloadRequest.getConnectTimeout();
        long readTimeout = this._downloadRequest.getReadTimeout();
        long writeTimeout = this._downloadRequest.getWriteTimeout();
        long requestQueueTime = this._downloadRequest.getRequestQueueTime();
        C17161q c17161q2 = this.monitor;
        if (c17161q2 != null) {
            c17161q2.m114699a(timeout);
            this.monitor.m114713b(connectTimeout);
            this.monitor.m114716c(readTimeout);
            this.monitor.m114719d(writeTimeout);
            this.monitor.m114720d("queue");
            this.monitor.m114728j(requestQueueTime);
        }
        String str = String.format(Locale.ENGLISH, FORMAT_RANGE, Long.valueOf(downloadedBytes));
        try {
            OkHttpClient.Builder builderNewBuilder = GlobalComponent.getInstance().getOkHttpClient().newBuilder();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            OkHttpClient okHttpClientBuild = builderNewBuilder.connectTimeout(connectTimeout, timeUnit).readTimeout(readTimeout, timeUnit).writeTimeout(writeTimeout, timeUnit).callTimeout(Math.max(0L, timeout), timeUnit).eventListener(new OKHTTPEventListener(this.monitor)).retryOnConnectionFailure(true).build();
            Request requestBuild = new Request.Builder().url(downloadUrl).cacheControl(new CacheControl.Builder().noCache().build()).addHeader(CONNECTION, "close").addHeader(Command.HTTP_HEADER_RANGE, str).removeHeader("User-Agent").addHeader("User-Agent", Command.DEFAULT_USER_AGENT).build();
            this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_HOST, requestBuild.url().host());
            this._downloaderReporter.add("url", downloadUrl);
            Call callNewCall = okHttpClientBuild.newCall(requestBuild);
            ?? r2 = 0;
            Response response = null;
            try {
                try {
                    Response responseExecute = callNewCall.execute();
                    try {
                        if (!Objects.isNull(responseExecute) && !Objects.isNull(responseExecute.body())) {
                            int iCode = responseExecute.code();
                            C17161q c17161q3 = this.monitor;
                            if (c17161q3 != null) {
                                c17161q3.m114698a(iCode);
                            }
                            this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RESPONSE_CODE, String.valueOf(iCode));
                            if (responseExecute.isSuccessful()) {
                                this._etag = responseExecute.header(Command.HTTP_HEADER_ETAG, "");
                                OkHTTPFileDownloadTask okHTTPFileDownloadTask2 = this;
                                this._downloadResponse = okHTTPFileDownloadTask2.handlerRequestSuccessful(saveFileName, cacheDirectoryPath, downloadId, responseExecute, iCode);
                                Objects.closeInputStream(this._inputStream);
                                Objects.closeOutputStream(this._outputStream);
                                Objects.closeResponse(responseExecute);
                                Objects.closeResponseBody(this._responseBody);
                                okHTTPFileDownloadTask = okHTTPFileDownloadTask2;
                                r2 = okHTTPFileDownloadTask2;
                                if (!callNewCall.isCanceled()) {
                                    callNewCall.cancel();
                                    r2 = okHTTPFileDownloadTask;
                                }
                                reportDownloadMessage();
                                return this._downloadResponse;
                            }
                            this._downloadResponse.setError(new IOException(RESPONSE_CODE + iCode));
                            DownloadResponse downloadResponse = this._downloadResponse;
                            Objects.closeInputStream(this._inputStream);
                            Objects.closeOutputStream(this._outputStream);
                            Objects.closeResponse(responseExecute);
                            Objects.closeResponseBody(this._responseBody);
                            if (!callNewCall.isCanceled()) {
                                callNewCall.cancel();
                            }
                            reportDownloadMessage();
                            return downloadResponse;
                        }
                        this._downloadResponse.setError(new IOException(RESPONSE_IS_NULL));
                        DownloadResponse downloadResponse2 = this._downloadResponse;
                        Objects.closeInputStream(this._inputStream);
                        Objects.closeOutputStream(this._outputStream);
                        Objects.closeResponse(responseExecute);
                        Objects.closeResponseBody(this._responseBody);
                        if (!callNewCall.isCanceled()) {
                            callNewCall.cancel();
                        }
                        reportDownloadMessage();
                        return downloadResponse2;
                    } catch (Exception e3) {
                        e = e3;
                        response = responseExecute;
                        handlerException(saveFileName, cacheDirectoryPath, downloadId, e);
                        Objects.closeInputStream(this._inputStream);
                        Objects.closeOutputStream(this._outputStream);
                        Objects.closeResponse(response);
                        Objects.closeResponseBody(this._responseBody);
                        okHTTPFileDownloadTask = response;
                        r2 = response;
                        if (!callNewCall.isCanceled()) {
                        }
                        reportDownloadMessage();
                        return this._downloadResponse;
                    } catch (Throwable th) {
                        th = th;
                        r2 = responseExecute;
                        Objects.closeInputStream(this._inputStream);
                        Objects.closeOutputStream(this._outputStream);
                        Objects.closeResponse(r2);
                        Objects.closeResponseBody(this._responseBody);
                        if (!callNewCall.isCanceled()) {
                            callNewCall.cancel();
                        }
                        reportDownloadMessage();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Exception e5) {
            handlerException(saveFileName, cacheDirectoryPath, downloadId, e5);
            this._downloadResponse.setSuccessful(false);
            return this._downloadResponse;
        }
    }
}
