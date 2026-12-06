
package com.employee.suite;

import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectPackages({
        "com.employee.dao",
        "com.employee.service",
        "com.employee.integration"
})
public class CommonTestSuite {

}
