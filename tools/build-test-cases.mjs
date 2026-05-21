import fs from "node:fs/promises";
import { SpreadsheetFile, Workbook } from "@oai/artifact-tool";

const workbook = Workbook.create();
const sheet = workbook.worksheets.add("Test Cases");
sheet.showGridLines = false;

const rows = [
  [
    "Test Case ID",
    "Type",
    "Description",
    "Preconditions",
    "Steps",
    "Expected Result",
    "Actual Result",
    "Automation",
  ],
  [
    "TC-UNIT-001",
    "Unit",
    "Deposit valid positive amount",
    "Account A-100 exists with balance 100.00",
    "1. Create account\n2. Deposit 50.00\n3. Read balance",
    "Balance is 150.00",
    "Pass",
    "BankAccountTest.depositAddsPositiveAmountToBalance",
  ],
  [
    "TC-UNIT-002",
    "Unit",
    "Reject invalid deposit amounts",
    "Account A-100 exists with balance 100.00",
    "1. Try deposit 0.00\n2. Try deposit -10.00\n3. Try deposit NaN",
    "Each operation throws IllegalArgumentException",
    "Pass",
    "BankAccountTest.depositRejectsInvalidAmounts",
  ],
  [
    "TC-UNIT-003",
    "Unit",
    "Withdraw valid positive amount",
    "Account A-100 exists with balance 100.00",
    "1. Withdraw 40.00\n2. Read balance",
    "Balance is 60.00",
    "Pass",
    "BankAccountTest.withdrawSubtractsPositiveAmountFromBalance",
  ],
  [
    "TC-UNIT-004",
    "Unit",
    "Reject invalid withdraw amounts",
    "Account A-100 exists with balance 100.00",
    "1. Try withdraw 0.00\n2. Try withdraw -10.00\n3. Try withdraw infinity",
    "Each operation throws IllegalArgumentException",
    "Pass",
    "BankAccountTest.withdrawRejectsInvalidAmounts",
  ],
  [
    "TC-UNIT-005",
    "Unit",
    "Reject withdrawal with insufficient funds",
    "Account A-100 exists with balance 100.00",
    "1. Try withdraw 125.00\n2. Read balance",
    "Exception is thrown and balance remains 100.00",
    "Pass",
    "BankAccountTest.withdrawRejectsInsufficientFundsAndKeepsBalanceUnchanged",
  ],
  [
    "TC-INT-001",
    "Integration",
    "Transfer between two accounts",
    "CHK-1 balance is 1000.00; SAV-1 balance is 500.00",
    "1. Transfer 250.00 from CHK-1 to SAV-1\n2. Read both balances",
    "CHK-1 balance is 750.00 and SAV-1 balance is 750.00",
    "Pass",
    "BankServiceIT.transfersMoneyBetweenTwoAccounts",
  ],
  [
    "TC-INT-002",
    "Integration",
    "Transfer fails because of insufficient balance",
    "CHK-1 balance is 1000.00; SAV-1 balance is 500.00",
    "1. Transfer 750.00 from SAV-1 to CHK-1\n2. Read both balances",
    "Exception is thrown; balances remain unchanged",
    "Pass",
    "BankServiceIT.transferFailureDueToInsufficientBalanceDoesNotMoveMoney",
  ],
  [
    "TC-INT-003",
    "Integration",
    "Multiple sequential operations",
    "CHK-1 balance is 1000.00; SAV-1 balance is 500.00",
    "1. Deposit 100.00 into CHK-1\n2. Withdraw 75.00 from SAV-1\n3. Transfer 225.00 from CHK-1 to SAV-1",
    "CHK-1 balance is 875.00 and SAV-1 balance is 650.00",
    "Pass",
    "BankServiceIT.supportsMultipleSequentialOperations",
  ],
  [
    "TC-INT-004",
    "Integration",
    "Reject operations for missing accounts",
    "Only CHK-1 and SAV-1 exist",
    "1. Deposit to MISSING\n2. Withdraw from MISSING\n3. Transfer to MISSING",
    "Each operation throws IllegalArgumentException",
    "Pass",
    "BankServiceIT.rejectsOperationsForMissingAccounts",
  ],
  [
    "TC-PERF-001",
    "Performance",
    "Concurrent deposit, withdraw, and transfer workload",
    "JMeter performance profile is available",
    "1. Run mvn verify -Pperformance\n2. Open JMeter aggregate report or generated dashboard",
    "Throughput, response time, and error rate are captured",
    "Pass",
    "src/test/jmeter/bank-system-performance.jmx",
  ],
];

sheet.getRange("A1:H11").values = rows;
sheet.tables.add("A1:H11", true, "TestCasesTable");

sheet.getRange("A1:H1").format = {
  fill: "#1F4E79",
  font: { bold: true, color: "#FFFFFF" },
  wrapText: true,
};
sheet.getRange("A2:H11").format = {
  wrapText: true,
  verticalAlignment: "Top",
};
sheet.getRange("A:A").format.columnWidthPx = 110;
sheet.getRange("B:B").format.columnWidthPx = 95;
sheet.getRange("C:C").format.columnWidthPx = 240;
sheet.getRange("D:D").format.columnWidthPx = 240;
sheet.getRange("E:E").format.columnWidthPx = 300;
sheet.getRange("F:F").format.columnWidthPx = 285;
sheet.getRange("G:G").format.columnWidthPx = 120;
sheet.getRange("H:H").format.columnWidthPx = 320;
sheet.getRange("A1:H11").format.borders = {
  insideHorizontal: { style: "Continuous", color: "#D9E2F3" },
  insideVertical: { style: "Continuous", color: "#D9E2F3" },
  edgeTop: { style: "Continuous", color: "#1F4E79" },
  edgeBottom: { style: "Continuous", color: "#1F4E79" },
};
sheet.freezePanes.freezeRows(1);

await fs.mkdir("docs", { recursive: true });

const xlsx = await SpreadsheetFile.exportXlsx(workbook);
await xlsx.save("docs/test-cases.xlsx");
console.log("Created docs/test-cases.xlsx");
