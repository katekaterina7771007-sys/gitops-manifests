# gitops-manifests

Лабораторна робота № 3 з курсу «DevOps інженерія»  
Виконала: студентка групи ПЗ-25-1 **Катерина Плахотнюк**  
Дніпровський національний університет імені Олеся Гончара (ФПМІТ)

## Опис проєкту
Реалізація середовища GitOps CI/CD на базі локальної віртуальної машини (Vagrant + VirtualBox, Ubuntu 22.04), кластера Kubernetes (Minikube) та інструменту безперервного доставлення **Argo CD**.

## Основні файли та конфігурації
- `Vagrantfile` — опис віртуальної машини (Ubuntu Jammy, VirtualBox)
- `setup-env.yml` — Ansible-плейбук для встановлення необхідних утиліт
- `main.tf` — конфігурація Terraform
- `get_helm.sh` — скрипт встановлення Helm
- `argo-app.yaml` — маніфест застосунку Argo CD (`gitops-demo-app`)
- `k8s/` — Kubernetes-маніфести застосунку (`deployment.yaml`, `service.yaml`, `ingress.yaml`)

## Основні команди перевірки
```bash
kubectl get nodes
kubectl -n argocd get pods
kubectl -n argocd get applications -o wide
kubectl get deploy,rs,pods,svc,ing -A
