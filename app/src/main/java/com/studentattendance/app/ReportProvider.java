package com.studentattendance.app;
import android.content.*;import android.database.*;import android.net.Uri;import android.os.ParcelFileDescriptor;import android.provider.OpenableColumns;import java.io.*;
public class ReportProvider extends ContentProvider {
 public boolean onCreate(){return true;}
 private File file(Uri u){String n=u.getLastPathSegment();if(n==null||!n.matches("Student-Attendance-[0-9]+\\.(pdf|csv)"))throw new IllegalArgumentException("Invalid report");return new File(new File(getContext().getCacheDir(),"reports"),n);}
 public String getType(Uri u){return file(u).getName().endsWith(".pdf")?"application/pdf":"text/csv";}
 public ParcelFileDescriptor openFile(Uri u,String mode)throws FileNotFoundException{if(!mode.equals("r"))throw new FileNotFoundException();return ParcelFileDescriptor.open(file(u),ParcelFileDescriptor.MODE_READ_ONLY);}
 public Cursor query(Uri u,String[] projection,String selection,String[] args,String sort){File f=file(u);String[] cols=projection==null?new String[]{OpenableColumns.DISPLAY_NAME,OpenableColumns.SIZE}:projection;MatrixCursor c=new MatrixCursor(cols);Object[] vals=new Object[cols.length];for(int i=0;i<cols.length;i++){if(cols[i].equals(OpenableColumns.DISPLAY_NAME))vals[i]=f.getName();else if(cols[i].equals(OpenableColumns.SIZE))vals[i]=f.length();}c.addRow(vals);return c;}
 public Uri insert(Uri u,ContentValues v){throw new UnsupportedOperationException();}public int delete(Uri u,String s,String[] a){throw new UnsupportedOperationException();}public int update(Uri u,ContentValues v,String s,String[] a){throw new UnsupportedOperationException();}
}
