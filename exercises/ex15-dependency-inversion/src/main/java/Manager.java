public class Manager {

  private IWorker worker;

  public void setWorker(IWorker worker) {
    this.worker = worker;
  }

  public String manage() {
    return worker.work();
  }
}
