totalPayroll(Employee[] staff)
  double total = 0
  for each e in staff
    total += e.calculatePay()
  return total

// two overloaded methods (compile-time polymorphism)
calculateBonus(Employee e)
  return e.calculatePay() * 0.10

calculateBonus(Employee e, double percent)
  return e.calculatePay() * (percent / 100.0)

describe(Employee e)
  // pattern matching with instanceof (Java 16+)
  if (e instanceof HourlyEmployee h)
    return "… worked " + h.getHoursWorked() + " hours"   // you need a getter
  else if (e instanceof CommissionEmployee c)
    return "… sold GHS " + c.getSalesTotal()
  else
    return "… is on a fixed amount"
