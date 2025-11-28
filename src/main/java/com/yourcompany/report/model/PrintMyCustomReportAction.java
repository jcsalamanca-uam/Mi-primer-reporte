package com.yourcompany.report.model;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JasperReport;
import org.openxava.actions.JasperReportBaseAction;

import java.util.Map;

public class PrintMyCustomReportAction extends JasperReportBaseAction {


    @Override
    protected JRDataSource getDataSource() throws Exception {
        return new JREmptyDataSource();
    }

    @Override
    protected String getJRXML() throws Exception {
        return "MyCustomReport.jrxml";
    }

    @Override
    protected Map getParameters() throws Exception {
        return Map.of();
    }
}
