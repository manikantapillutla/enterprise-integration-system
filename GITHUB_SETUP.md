# GitHub Setup Guide

## 🎯 Step-by-Step Instructions

### **Step 1: Create GitHub Repository**

1. Go to [GitHub.com](https://github.com)
2. Click **"New repository"** (green button)
3. Fill in repository details:
   - **Repository name**: `e-commerce-microservices`
   - **Description**: `Production-ready microservices architecture with Spring Boot`
   - **Visibility**: Choose Public or Private
   - **Initialize with**: ❌ (don't add README, .gitignore, or license)
4. Click **"Create repository"**

### **Step 2: Initialize Local Git Repository**

```bash
# Navigate to your project directory
cd f:/Profolio_Projects

# Initialize Git repository
git init

# Configure Git (if not already configured)
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"

# Add all files to staging
git add .

# Commit all files
git commit -m "feat: implement e-commerce microservices architecture

- Add Eureka server for service discovery
- Add API gateway with JWT authentication
- Add user service with authentication endpoints
- Add product service with catalog management
- Add notification service for messaging
- Add integration service for event processing
- Add React frontend with Material-UI
- Add Docker Compose for containerization
- Add CI/CD pipeline with GitHub Actions
- Add comprehensive documentation"
```

### **Step 3: Connect to GitHub Repository**

```bash
# Add remote repository (replace YOUR_USERNAME with your GitHub username)
git remote add origin https://github.com/YOUR_USERNAME/e-commerce-microservices.git

# Push to GitHub (first time)
git push -u origin main

# If you get an error about main branch not existing
git branch -M main
git push -u origin main
```

### **Step 4: Create Development Branches**

```bash
# Create develop branch
git checkout -b develop
git push -u origin develop

# Go back to main
git checkout main

# Create feature branches
git checkout -b feature/user-authentication
git push -u origin feature/user-authentication

git checkout -b feature/product-catalog
git push -u origin feature/product-catalog

git checkout -b feature/api-gateway
git push -u origin feature/api-gateway
```

## 🔧 Alternative: Using GitHub CLI

If you have GitHub CLI installed (`gh`):

```bash
# Authenticate with GitHub
gh auth login

# Create repository and push in one command
gh repo create e-commerce-microservices --public --source=. --push --remote=origin

# Or for private repository
gh repo create e-commerce-microservices --private --source=. --push --remote=origin
```

## 📋 Complete Commands Summary

```bash
# 1. Initialize repository
cd f:/Profolio_Projects
git init
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"

# 2. Add and commit files
git add .
git commit -m "feat: implement e-commerce microservices architecture"

# 3. Connect to GitHub (replace YOUR_USERNAME)
git remote add origin https://github.com/YOUR_USERNAME/e-commerce-microservices.git
git branch -M main

# 4. Push to GitHub
git push -u origin main

# 5. Create develop branch
git checkout -b develop
git push -u origin develop

# 6. Create feature branches
git checkout -b feature/user-authentication
git push -u origin feature/user-authentication
git checkout main
```

## 🎯 After Pushing to GitHub

### **Enable GitHub Actions**
1. Go to your repository on GitHub
2. Click **"Actions"** tab
3. Click **"I understand my workflows, go ahead and enable them"**

### **Configure Repository Settings**
1. Go to **Settings** → **Branches**
2. Add branch protection rules for `main` branch:
   - Require pull request reviews
   - Require status checks to pass before merging
   - Include CI/CD checks

### **Add Secrets for CI/CD**
Go to **Settings** → **Secrets and variables** → **Actions** and add:
- `DOCKER_USERNAME` (if using Docker Hub)
- `DOCKER_PASSWORD` (if using Docker Hub)
- `DATABASE_URL` (production database)
- Other environment-specific secrets

## 🔍 Verify Everything is Working

### **Check Repository Structure**
Your GitHub repository should show:
```
e-commerce-microservices/
├── .github/
│   └── workflows/
│       ├── ci-cd.yml
│       └── microservices-ci.yml
├── docs/
│   └── SERVICE_TEMPLATE.md
├── eureka-server/
├── api-gateway/
├── user/
├── product-service/
├── notification-service/
├── integration-service/
├── order-ui/
├── docker-compose.yml
├── README.md
├── ARCHITECTURE.md
└── .gitignore
```

### **Check GitHub Actions**
1. Go to **Actions** tab
2. You should see workflows running
3. Check if all tests pass and Docker images build successfully

### **Check Services**
After cloning the repository on another machine or in CI/CD:
```bash
# Test that everything works
docker-compose up -d
```

## 🚀 Next Steps

1. **Invite Collaborators**: Go to Settings → Collaborators and teams
2. **Set up Project Board**: Go to Projects → New project
3. **Configure Issues**: Add issue templates for bugs and features
4. **Set up Wiki**: Add detailed documentation
5. **Enable GitHub Pages**: For documentation site (optional)

## 🐛 Troubleshooting

### **Common Issues**

**Error: "failed to push some refs"**
```bash
# Pull first, then push
git pull origin main --rebase
git push origin main
```

**Error: "Authentication failed"**
```bash
# Use personal access token or SSH key
# Generate token at: https://github.com/settings/tokens
git remote set-url origin https://YOUR_TOKEN@github.com/YOUR_USERNAME/e-commerce-microservices.git
```

**Error: "remote origin already exists"**
```bash
# Remove existing remote and add new one
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/e-commerce-microservices.git
```

**Large Files Issue**
```bash
# If you have large files, use Git LFS
git lfs install
git lfs track "*.jar"
git add .gitattributes
git commit -m "Add Git LFS tracking"
```

---

🎉 **Congratulations!** Your microservices project is now on GitHub with proper CI/CD, documentation, and version control!
